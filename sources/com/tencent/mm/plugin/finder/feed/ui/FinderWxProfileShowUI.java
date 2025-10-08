package com.tencent.mm.plugin.finder.feed.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderWxProfileShowUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderWxProfileShowUI extends MMFinderUI {
    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.afu;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        int i16;
        super.onCreate(bundle);
        setBackBtn(new vl(this), R.raw.icons_filled_close);
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.aaw));
        TextView textView = (TextView) findViewById(R.id.ec7);
        com.tencent.mm.ui.oj.p0(textView.getPaint());
        textView.setOnClickListener(new wl(this));
        String stringExtra = getIntent().getStringExtra("SWITCH_TO_USERNAME");
        if (stringExtra == null) {
            stringExtra = "";
        }
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("Contact_Finder_Buffer");
        com.tencent.mm.sdk.platformtools.m2.j("FinderWxProfileShowUI", "username:" + stringExtra + ", contactBuffer:" + byteArrayExtra, null);
        String string = getResources().getString(R.string.crb, stringExtra);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        ((TextView) findViewById(R.id.ec6)).setText(string);
        View viewFindViewById = findViewById(R.id.f41031ec5);
        if (byteArrayExtra != null) {
            FinderContact finderContact = new FinderContact();
            finderContact.parseFrom(byteArrayExtra);
            ImageView imageView = (ImageView) findViewById(R.id.e7n);
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarA = p1Var.a();
            oe2.w wVar = new oe2.w(finderContact.getHeadUrl(), null, 2, null);
            kotlin.jvm.internal.o.d(imageView);
            dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
            String nickname = finderContact.getNickname();
            String str = nickname != null ? nickname : "";
            TextView textView2 = (TextView) findViewById(R.id.e7v);
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this, str));
            i16 = 0;
        } else {
            i16 = 4;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderWxProfileShowUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderWxProfileShowUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
