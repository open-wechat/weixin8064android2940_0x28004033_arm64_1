package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.di1;
import wq4.ei1;
import wq4.fi1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveAnchorSettingUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveAnchorSettingUI extends MMLiveFinderUI {

    /* renamed from: s, reason: collision with root package name */
    public final String f103528s = "FinderLiveAnchorSettingUI";

    public final void U6(fi1 fi1Var) {
        View viewFindViewById;
        View viewFindViewById2;
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.moh);
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        LinkedList<ei1> list = fi1Var.getList(0);
        kotlin.jvm.internal.o.f(list, "getFunctions(...)");
        for (ei1 ei1Var : list) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(1);
            linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            LinkedList list2 = ei1Var.getList(0);
            if (list2 != null) {
                int i16 = 0;
                for (Object obj : list2) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    di1 di1Var = (di1) obj;
                    View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.awv, (ViewGroup) linearLayout2, false);
                    if (i16 == ei1Var.getList(0).size() - 1 && (viewFindViewById = viewInflate.findViewById(R.id.hps)) != null && (viewFindViewById2 = viewFindViewById.findViewById(R.id.d0v)) != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveAnchorSettingUI", "buildSettingLayout", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveCreatorService;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveAnchorSettingUI", "buildSettingLayout", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveCreatorService;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    viewInflate.setOnClickListener(new x7(di1Var, this));
                    s65.a1.h(viewInflate, new y7(this, di1Var));
                    TextView textView = (TextView) viewInflate.findViewById(R.id.hjq);
                    if (textView != null) {
                        String string = di1Var.getString(1);
                        if (string == null) {
                            string = "";
                        }
                        textView.setText(string);
                    }
                    linearLayout2.addView(viewInflate, new LinearLayout.LayoutParams(-1, -2));
                    i16 = i17;
                }
            }
            if (linearLayout != null) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.topMargin = (int) getContext().getResources().getDimension(R.dimen.f36550dv);
                layoutParams.setMargins(0, 0, 0, getResources().getDimensionPixelSize(R.dimen.f36518cz));
                linearLayout.addView(linearLayout2, layoutParams);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44936e40;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.f44936e40);
        setBackBtn(new z7(this));
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("service");
        String stringExtra = getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        if (byteArrayExtra == null || stringExtra == null) {
            return;
        }
        try {
            setMMTitle(stringExtra);
            fi1 fi1Var = new fi1();
            fi1Var.fromProtobuf(byteArrayExtra);
            U6(fi1Var);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f103528s, "parse service error: " + e16.getMessage(), null);
            finish();
        }
    }
}
