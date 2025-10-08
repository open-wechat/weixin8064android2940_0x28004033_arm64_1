package com.tencent.mm.plugin.clean.ui.fileindexui;

import android.os.Bundle;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.vas.VASActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import ko1.q2;
import ko1.s2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.l;
import p55.d;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingChooseConvUI;", "Lcom/tencent/mm/ui/vas/VASActivity;", "<init>", "()V", "ko1/q2", "ko1/r2", "app_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes3.dex */
public final class CleanChattingChooseConvUI extends VASActivity {

    /* renamed from: g */
    public static final /* synthetic */ int f90325g = 0;

    /* renamed from: e */
    public List f90326e;

    /* renamed from: f */
    public int f90327f;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.e0p;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String string;
        String string2;
        super.onCreate(bundle);
        setBackBtn(new s2(this), R.raw.actionbar_icon_dark_close);
        setActionbarColor(getColor(R.color.aaw));
        setMMTitle("");
        String[] stringArrayExtra = getIntent().getStringArrayExtra("u");
        long[] longArrayExtra = getIntent().getLongArrayExtra("m");
        if (stringArrayExtra == null || longArrayExtra == null || stringArrayExtra.length != longArrayExtra.length) {
            StringBuilder sb6 = new StringBuilder("Invalid talker or msgId list: ");
            if (stringArrayExtra != null) {
                string = Arrays.toString(stringArrayExtra);
                o.f(string, "toString(...)");
            } else {
                string = null;
            }
            sb6.append(string);
            sb6.append(APLogFileUtil.SEPARATOR_LOG);
            if (longArrayExtra != null) {
                string2 = Arrays.toString(longArrayExtra);
                o.f(string2, "toString(...)");
            } else {
                string2 = null;
            }
            sb6.append(string2);
            m2.e("MicroMsg.CleanChattingChooseConvUI", sb6.toString(), null);
            finish();
            return;
        }
        ArrayList arrayList = new ArrayList(stringArrayExtra.length);
        int length = stringArrayExtra.length;
        for (int i16 = 0; i16 < length; i16++) {
            arrayList.add(new l(stringArrayExtra[i16], Long.valueOf(longArrayExtra[i16])));
        }
        this.f90326e = arrayList;
        this.f90327f = getIntent().getIntExtra("t", 0);
        ((RecyclerView) findViewById(R.id.i3p)).setAdapter(new q2(this));
        int i17 = this.f90327f;
        char c16 = i17 != 1 ? i17 != 3 ? (char) 2 : (char) 1 : (char) 0;
        TextView textView = (TextView) findViewById(R.id.obc);
        String str = getResources().getStringArray(R.array.b4)[c16];
        o.f(str, "get(...)");
        String str2 = String.format(str, Arrays.copyOf(new Object[]{Integer.valueOf(longArrayExtra.length)}, 1));
        o.f(str2, "format(...)");
        textView.setText(str2);
        ((TextView) findViewById(R.id.cu2)).setText(getResources().getStringArray(R.array.b3)[c16]);
    }
}
