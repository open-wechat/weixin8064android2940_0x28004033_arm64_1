package fh1;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLiteTaskDetailUI;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import hl.s2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class o0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f229281d;

    /* renamed from: e */
    public final /* synthetic */ RoamLiteTaskDetailUI f229282e;

    /* renamed from: f */
    public final /* synthetic */ jh1.j0 f229283f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.q0 f229284g;

    /* renamed from: h */
    public final /* synthetic */ jh1.i0 f229285h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(RoamLiteTaskDetailUI roamLiteTaskDetailUI, jh1.j0 j0Var, com.tencent.wechat.aff.affroam.q0 q0Var, jh1.i0 i0Var, Continuation continuation) {
        super(2, continuation);
        this.f229282e = roamLiteTaskDetailUI;
        this.f229283f = j0Var;
        this.f229284g = q0Var;
        this.f229285h = i0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o0(this.f229282e, this.f229283f, this.f229284g, this.f229285h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f229281d;
        RoamLiteTaskDetailUI roamLiteTaskDetailUI = this.f229282e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f229281d = 1;
            if (RoamLiteTaskDetailUI.L6(roamLiteTaskDetailUI, this.f229283f, this.f229284g, this.f229285h, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        s2 s2Var = roamLiteTaskDetailUI.f87289g;
        if (s2Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        if (s2Var.f262928b == null) {
            s2Var.f262928b = (TextView) s2Var.f262927a.findViewById(R.id.knt);
        }
        TextView textView = s2Var.f262928b;
        zg1.c cVar = zg1.c.f444641a;
        com.tencent.wechat.aff.affroam.g gVar = roamLiteTaskDetailUI.f87288f;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("pkgInfo");
            throw null;
        }
        textView.setText(cVar.a(gVar));
        s2 s2Var2 = roamLiteTaskDetailUI.f87289g;
        if (s2Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        if (s2Var2.f262929c == null) {
            s2Var2.f262929c = (WeImageView) s2Var2.f262927a.findViewById(R.id.ria);
        }
        s2Var2.f262929c.setImageResource(R.raw.icons_outlined_display_backup);
        return oh5.f0.f319900a;
    }
}
