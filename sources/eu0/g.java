package eu0;

import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbiz.ui.BizProfileCardFragment;
import com.tencent.mm.ui.oj;
import com.tencent.wechat.iam.biz.n;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class g implements n {

    /* renamed from: a */
    public final /* synthetic */ BizProfileCardFragment f223972a;

    public g(BizProfileCardFragment bizProfileCardFragment) {
        this.f223972a = bizProfileCardFragment;
    }

    @Override // com.tencent.wechat.iam.biz.n
    public final void complete(boolean z16) {
        BizProfileCardFragment bizProfileCardFragment = this.f223972a;
        if (!z16) {
            hl.e eVar = bizProfileCardFragment.f66751o;
            if (eVar == null) {
                o.o("binding");
                throw null;
            }
            if (eVar.f262572c == null) {
                eVar.f262572c = (TextView) eVar.f262570a.findViewById(R.id.tw5);
            }
            oj.o0(eVar.f262572c.getPaint(), 0.8f);
            hl.e eVar2 = bizProfileCardFragment.f66751o;
            if (eVar2 == null) {
                o.o("binding");
                throw null;
            }
            if (eVar2.f262581l == null) {
                eVar2.f262581l = (RelativeLayout) eVar2.f262570a.findViewById(R.id.tq9);
            }
            eVar2.f262581l.setVisibility(8);
            hl.e eVar3 = bizProfileCardFragment.f66751o;
            if (eVar3 == null) {
                o.o("binding");
                throw null;
            }
            if (eVar3.f262580k == null) {
                eVar3.f262580k = (RelativeLayout) eVar3.f262570a.findViewById(R.id.u68);
            }
            eVar3.f262580k.setVisibility(8);
            hl.e eVar4 = bizProfileCardFragment.f66751o;
            if (eVar4 == null) {
                o.o("binding");
                throw null;
            }
            if (eVar4.f262583n == null) {
                eVar4.f262583n = (RelativeLayout) eVar4.f262570a.findViewById(R.id.tw3);
            }
            RelativeLayout relativeLayout = eVar4.f262583n;
            relativeLayout.setVisibility(0);
            relativeLayout.setOnClickListener(new e(bizProfileCardFragment));
            return;
        }
        hl.e eVar5 = bizProfileCardFragment.f66751o;
        if (eVar5 == null) {
            o.o("binding");
            throw null;
        }
        if (eVar5.f262575f == null) {
            eVar5.f262575f = (TextView) eVar5.f262570a.findViewById(R.id.tqa);
        }
        oj.o0(eVar5.f262575f.getPaint(), 0.8f);
        hl.e eVar6 = bizProfileCardFragment.f66751o;
        if (eVar6 == null) {
            o.o("binding");
            throw null;
        }
        if (eVar6.f262582m == null) {
            eVar6.f262582m = (TextView) eVar6.f262570a.findViewById(R.id.u6_);
        }
        oj.o0(eVar6.f262582m.getPaint(), 0.8f);
        hl.e eVar7 = bizProfileCardFragment.f66751o;
        if (eVar7 == null) {
            o.o("binding");
            throw null;
        }
        if (eVar7.f262581l == null) {
            eVar7.f262581l = (RelativeLayout) eVar7.f262570a.findViewById(R.id.tq9);
        }
        RelativeLayout relativeLayout2 = eVar7.f262581l;
        relativeLayout2.setVisibility(0);
        relativeLayout2.setOnClickListener(new c(bizProfileCardFragment));
        hl.e eVar8 = bizProfileCardFragment.f66751o;
        if (eVar8 == null) {
            o.o("binding");
            throw null;
        }
        if (eVar8.f262580k == null) {
            eVar8.f262580k = (RelativeLayout) eVar8.f262570a.findViewById(R.id.u68);
        }
        RelativeLayout relativeLayout3 = eVar8.f262580k;
        relativeLayout3.setVisibility(0);
        relativeLayout3.setOnClickListener(new d(bizProfileCardFragment));
        hl.e eVar9 = bizProfileCardFragment.f66751o;
        if (eVar9 == null) {
            o.o("binding");
            throw null;
        }
        if (eVar9.f262583n == null) {
            eVar9.f262583n = (RelativeLayout) eVar9.f262570a.findViewById(R.id.tw3);
        }
        eVar9.f262583n.setVisibility(8);
    }
}
