package k72;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f286765d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f286766e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f286767f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f286768g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f286769h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ r0 f286770i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(m82.h hVar, Continuation continuation, int i16, String str, String str2, kotlin.jvm.internal.h0 h0Var, r0 r0Var) {
        super(2, continuation);
        this.f286765d = hVar;
        this.f286766e = i16;
        this.f286767f = str;
        this.f286768g = str2;
        this.f286769h = h0Var;
        this.f286770i = r0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f286765d, continuation, this.f286766e, this.f286767f, this.f286768g, this.f286769h, this.f286770i);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f0 f0Var = (f0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        f0Var.invokeSuspend(f0Var2);
        return f0Var2;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ch0.j jVar;
        String str;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f286765d).f303333b;
        m2.e("FinderLiveRequestSongController", "FinderLiveKtvModSongListRequest fail, modType: " + this.f286766e + ", mid: " + this.f286767f + ", uniqueId " + this.f286768g + " errMsg: " + aVar2 + ' ', null);
        ch0.j jVar2 = aVar2.f303331a;
        this.f286769h.f292782d = jVar2;
        Integer num = jVar2 != null ? new Integer(jVar2.f23798f) : null;
        boolean z16 = false;
        Integer[] numArr = {new Integer(-200307), new Integer(-200315)};
        int i16 = 0;
        while (true) {
            if (i16 >= 2) {
                break;
            }
            if (kotlin.jvm.internal.o.b(numArr[i16], num)) {
                z16 = true;
                break;
            }
            i16++;
        }
        if (z16 && (jVar = aVar2.f303331a) != null && (str = jVar.f23799g) != null) {
            Context contextB3 = this.f286770i.B3();
            int i17 = c4.f198366n;
            b4 b4Var = new b4(contextB3);
            b4Var.f198353c = str;
            b4Var.c();
        }
        return oh5.f0.f319900a;
    }
}
