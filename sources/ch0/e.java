package ch0;

import java.util.Objects;
import kotlin.Result;
import kotlinx.coroutines.q;
import kotlinx.coroutines.r;
import oh5.f0;

/* loaded from: classes4.dex */
public final class e implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.f f23783a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ma5.g f23784b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f23785c;

    public e(int i16, com.tencent.mm.protobuf.f fVar, ma5.g gVar, q qVar) {
        this.f23783a = fVar;
        this.f23784b = gVar;
        this.f23785c = qVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        Objects.toString(fVar);
        if (fVar.f66523d == null) {
            fVar.f66523d = this.f23783a;
        }
        this.f23784b.dead();
        ((r) this.f23785c).resumeWith(Result.m311constructorimpl(fVar));
        return f0.f319900a;
    }
}
