package rq0;

import android.app.Activity;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import java.nio.ByteBuffer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.vt2;

/* loaded from: classes6.dex */
public final class b3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f347788d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5 f347789e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Timeline f347790f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RecordConfigProvider f347791g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ zn0.g f347792h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MJTime f347793i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f347794m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f347795n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f347796o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(c5 c5Var, Timeline timeline, RecordConfigProvider recordConfigProvider, zn0.g gVar, MJTime mJTime, String str, String str2, com.tencent.mm.protobuf.g gVar2, Continuation continuation) {
        super(2, continuation);
        this.f347789e = c5Var;
        this.f347790f = timeline;
        this.f347791g = recordConfigProvider;
        this.f347792h = gVar;
        this.f347793i = mJTime;
        this.f347794m = str;
        this.f347795n = str2;
        this.f347796o = gVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b3(this.f347789e, this.f347790f, this.f347791g, this.f347792h, this.f347793i, this.f347794m, this.f347795n, this.f347796o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objS3;
        com.tencent.mm.protobuf.g gVarB;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f347788d;
        c5 c5Var = this.f347789e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f347788d = 1;
            objS3 = c5.S3(c5Var, this);
            if (objS3 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objS3 = obj;
        }
        boolean zBooleanValue = ((Boolean) objS3).booleanValue();
        zn0.c cVar = c5Var.f347831r1;
        Activity context = c5Var.getContext();
        Timeline timeline = this.f347790f;
        double milliseconds = timeline.l().toMilliseconds();
        RecordConfigProvider recordConfigProvider = this.f347791g;
        vt2 vt2Var = c5Var.m4().f65265i;
        boolean zA = c5Var.m4().a();
        zn0.g gVar = this.f347792h;
        MJTime mJTime = this.f347793i;
        String str = this.f347794m;
        String str2 = this.f347795n;
        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
        String strB = timeline.B();
        com.tencent.mm.protobuf.g gVarC = strB != null ? com.tencent.mm.protobuf.g.c(strB) : null;
        ByteBuffer byteBufferA = timeline.A();
        if (byteBufferA != null) {
            byte[] bArr = new byte[byteBufferA.capacity()];
            byteBufferA.rewind();
            byteBufferA.get(bArr);
            gVarB = com.tencent.mm.protobuf.g.b(bArr);
        } else {
            gVarB = null;
        }
        cVar.a(context, milliseconds, recordConfigProvider, vt2Var, zA, gVar, mJTime, str, str2, boolValueOf, gVarC, gVarB, this.f347796o);
        return oh5.f0.f319900a;
    }
}
