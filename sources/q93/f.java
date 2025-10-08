package q93;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f333996d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MultiTaskInfo f333997e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f333998f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, MultiTaskInfo multiTaskInfo, int i16) {
        super(0);
        this.f333996d = iVar;
        this.f333997e = multiTaskInfo;
        this.f333998f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        i iVar = this.f333996d;
        MultiTaskInfo multiTaskInfo = this.f333997e;
        h93.h hVarC = iVar.c(multiTaskInfo);
        if (hVarC != null) {
            hVarC.I3(multiTaskInfo, this.f333998f);
        }
        return f0.f319900a;
    }
}
