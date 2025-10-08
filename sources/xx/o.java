package xx;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.ecs.gift.ui.EcsGiftSendThanksLogicUI;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.v1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import kotlinx.coroutines.x0;
import nt0.x1;
import oh5.f0;
import p53.u0;
import tw4.e1;

/* loaded from: classes.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f428156d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f428157e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ EcsGiftSendThanksLogicUI f428158f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f428159g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(boolean z16, String str, EcsGiftSendThanksLogicUI ecsGiftSendThanksLogicUI, String str2, Continuation continuation) {
        super(2, continuation);
        this.f428156d = z16;
        this.f428157e = str;
        this.f428158f = ecsGiftSendThanksLogicUI;
        this.f428159g = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f428156d, this.f428157e, this.f428158f, this.f428159g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f428156d;
        f0 f0Var = f0.f319900a;
        String str = this.f428157e;
        EcsGiftSendThanksLogicUI ecsGiftSendThanksLogicUI = this.f428158f;
        if (!z16) {
            e1.x(ecsGiftSendThanksLogicUI, ecsGiftSendThanksLogicUI.getString(d3.E4(str) ? R.string.ncl : R.string.ncn), "", ecsGiftSendThanksLogicUI.getString(R.string.l_e), new k(ecsGiftSendThanksLogicUI));
            return f0Var;
        }
        v1 v1Var = new v1(ecsGiftSendThanksLogicUI);
        v1Var.j(R.layout.f44782e10);
        TextView textView = (TextView) v1Var.f198618f.findViewById(R.id.c_w);
        if (textView != null) {
            oj.o0(textView.getPaint(), 0.8f);
            ((o53.a) ((u0) n0.c(u0.class))).getClass();
            String strC = x1.c(str);
            boolean zE4 = d3.E4(str);
            String str2 = this.f428159g;
            textView.setText(zE4 ? ecsGiftSendThanksLogicUI.getResources().getString(R.string.ncf, str2, strC) : ecsGiftSendThanksLogicUI.getResources().getString(R.string.ncg, str2));
        }
        ImageView imageView = (ImageView) v1Var.f198618f.findViewById(R.id.snm);
        if (imageView != null) {
            imageView.setImageResource(d3.E4(str) ? R.drawable.d4w : R.drawable.d4x);
        }
        c0 c0Var = new c0();
        View viewFindViewById = v1Var.f198618f.findViewById(R.id.snk);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new l(v1Var));
        }
        View viewFindViewById2 = v1Var.f198618f.findViewById(R.id.snl);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new m(c0Var, v1Var));
        }
        v1Var.f198628s = new n(ecsGiftSendThanksLogicUI, c0Var);
        v1Var.q();
        return f0Var;
    }
}
