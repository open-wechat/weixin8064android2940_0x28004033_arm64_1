package com.tencent.mm.plugin.record.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.sdk.platformtools.f3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import oh3.a3;
import tw4.u7;

/* loaded from: classes7.dex */
public class g2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordVoiceBaseView f146187d;

    public g2(RecordVoiceBaseView recordVoiceBaseView) {
        this.f146187d = recordVoiceBaseView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean zB;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/record/ui/RecordVoiceBaseView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RecordVoiceBaseView recordVoiceBaseView = this.f146187d;
        String str = recordVoiceBaseView.f146116m;
        com.tencent.mm.modelbase.c1 c1Var = recordVoiceBaseView.f146114h.f319618d;
        if (c1Var == null) {
            m2.s("MicroMsg.RecordVoiceHelper", "check is play, but player is null", null);
        } else {
            ((vk.j) c1Var).b();
        }
        Context context = recordVoiceBaseView.f146113g;
        if (gp.b.C(context) || gp.b.v(context) || gp.b.e(context)) {
            ie0.a.h(this, "com/tencent/mm/plugin/record/ui/RecordVoiceBaseView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (!eo.i.b() && !x8.K0(recordVoiceBaseView.f146116m)) {
            u7.k(view.getContext(), null);
            ie0.a.h(this, "com/tencent/mm/plugin/record/ui/RecordVoiceBaseView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String str2 = recordVoiceBaseView.f146116m;
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        if (str2.equals(recordVoiceBaseView.f146114h.f319619e)) {
            com.tencent.mm.modelbase.c1 c1Var2 = recordVoiceBaseView.f146114h.f319618d;
            boolean zD = false;
            if (c1Var2 == null) {
                m2.s("MicroMsg.RecordVoiceHelper", "check is play, but player is null", null);
                zB = false;
            } else {
                zB = ((vk.j) c1Var2).b();
            }
            if (zB) {
                recordVoiceBaseView.c();
                recordVoiceBaseView.f146114h.c();
            } else {
                m2.j("MicroMsg.RecordVoiceBaseView", "resume play", null);
                a3 a3Var = recordVoiceBaseView.f146114h;
                a3Var.getClass();
                m2.j("MicroMsg.RecordVoiceHelper", "resume play", null);
                f3.a("keep_app_silent");
                com.tencent.mm.modelbase.c1 c1Var3 = a3Var.f319618d;
                if (c1Var3 == null) {
                    m2.s("MicroMsg.RecordVoiceHelper", "resum play error, player is null", null);
                } else {
                    zD = ((vk.j) c1Var3).d();
                }
                if (!zD) {
                    RecordVoiceBaseView.a(recordVoiceBaseView);
                }
            }
        } else {
            RecordVoiceBaseView.a(recordVoiceBaseView);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/record/ui/RecordVoiceBaseView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
