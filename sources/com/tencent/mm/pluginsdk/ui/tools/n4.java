package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CleanJumpChatEvent;
import com.tencent.mm.sdk.platformtools.y9;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class n4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bundle f181342d;

    /* renamed from: e */
    public final /* synthetic */ MiniQBReaderUI f181343e;

    public n4(MiniQBReaderUI miniQBReaderUI, Bundle bundle) {
        this.f181343e = miniQBReaderUI;
        this.f181342d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        ly4.a aVar;
        final MiniQBReaderUI miniQBReaderUI = this.f181343e;
        final Bundle bundle = this.f181342d;
        if (bundle != null) {
            int i16 = MiniQBReaderUI.Q;
            miniQBReaderUI.getClass();
            String string = bundle.getString("dn");
            View viewInflate = LayoutInflater.from(miniQBReaderUI).inflate(R.layout.e8j, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.taw);
            textView.getPaint().setFakeBoldText(true);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            float textSize = textView.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(miniQBReaderUI, string, textSize));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.pluginsdk.ui.tools.MiniQBReaderUI$$a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i17 = MiniQBReaderUI.Q;
                    MiniQBReaderUI miniQBReaderUI2 = miniQBReaderUI;
                    miniQBReaderUI2.getClass();
                    ArrayList arrayList = new ArrayList();
                    Bundle bundle2 = bundle;
                    arrayList.add(bundle2);
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/MiniQBReaderUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", miniQBReaderUI2, array);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(bundle2);
                    arrayList2.add(view);
                    Object[] array2 = arrayList2.toArray();
                    arrayList2.clear();
                    ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/MiniQBReaderUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", miniQBReaderUI2, array2);
                    CleanJumpChatEvent cleanJumpChatEvent = new CleanJumpChatEvent();
                    dl.b3 b3Var = cleanJumpChatEvent.f51409g;
                    b3Var.f212366a = miniQBReaderUI2;
                    b3Var.f212367b = bundle2;
                    cleanJumpChatEvent.e();
                    ie0.a.h(miniQBReaderUI2, "com/tencent/mm/pluginsdk/ui/tools/MiniQBReaderUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    ie0.a.h(miniQBReaderUI2, "com/tencent/mm/pluginsdk/ui/tools/MiniQBReaderUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            com.tencent.mm.xwebutil.i.f201469b = new oc0.q(viewInflate, 72, 0, 0, 0, 0);
        } else {
            com.tencent.mm.xwebutil.i.f201469b = null;
        }
        ((as.s) ((bs.a0) bv4.n0.c(bs.a0.class))).getClass();
        com.tencent.mm.xwebutil.i.f201468a = com.tencent.mm.pluginsdk.model.g3.p(miniQBReaderUI);
        xn0.c.f(miniQBReaderUI.f180961r.s(), miniQBReaderUI.f180961r.a(), false, miniQBReaderUI, miniQBReaderUI.f180954h, miniQBReaderUI.f180958o, miniQBReaderUI.f180955i, miniQBReaderUI.f180959p, miniQBReaderUI.f180957n, miniQBReaderUI.I, MiniQBReaderUI.M6(miniQBReaderUI, true), false, "", true, miniQBReaderUI.f180967x);
        oc0.r rVar = (oc0.r) bv4.n0.c(oc0.r.class);
        String str = miniQBReaderUI.f180955i;
        Intent intent = new Intent();
        ((nc0.u) rVar).getClass();
        com.tencent.xweb.k kVarH = com.tencent.xweb.n.h(str, true, intent);
        if (kVarH == com.tencent.xweb.k.X5) {
            ly4.b bVar = miniQBReaderUI.f180961r;
            if (bVar != null) {
                bVar.f301420z = true;
            }
            ly4.a aVar2 = miniQBReaderUI.f180962s;
            if (aVar2 != null) {
                String str2 = bVar.f13397a.field_id;
                aVar2.f301415q = true;
                aVar2.f301416r = false;
                aVar2.f301417s = str2;
            }
        } else if (kVarH == com.tencent.xweb.k.XWEB && (aVar = miniQBReaderUI.f180962s) != null) {
            String str3 = miniQBReaderUI.f180961r.f13397a.field_id;
            aVar.f301415q = false;
            aVar.f301416r = true;
            aVar.f301417s = str3;
        }
        Intent intent2 = new Intent();
        intent2.setAction("MINIQB_OPEN_RET");
        intent2.putExtra("op_type", "OPEN_MINI_QBREADER");
        intent2.setPackage(com.tencent.mm.sdk.platformtools.a3.f181961b);
        miniQBReaderUI.sendBroadcast(intent2, y9.a());
    }
}
