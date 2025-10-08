package pu4;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.r;
import oh5.f0;

/* loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f330814d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f330815e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Bundle bundle, r rVar) {
        super(1);
        this.f330814d = bundle;
        this.f330815e = rVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Bundle bundle = this.f330814d;
        bundle.putBoolean("task_result", zBooleanValue);
        r rVar = this.f330815e;
        if (rVar != null) {
            rVar.a(bundle);
        }
        return f0.f319900a;
    }
}
