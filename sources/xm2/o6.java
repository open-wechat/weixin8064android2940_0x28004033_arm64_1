package xm2;

import android.os.ConditionVariable;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import java.util.HashSet;

/* loaded from: classes14.dex */
public final class o6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f425106d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f425107e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6(FinderThumbPlayerProxy finderThumbPlayerProxy, di5.a aVar) {
        super(1);
        this.f425106d = finderThumbPlayerProxy;
        this.f425107e = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            HashSet hashSet = FinderThumbPlayerProxy.R1;
            ConditionVariable conditionVariable = this.f425106d.f122883r1;
            if (conditionVariable != null) {
                conditionVariable.open();
            }
        } else {
            HashSet hashSet2 = FinderThumbPlayerProxy.R1;
            com.tencent.mm.sdk.platformtools.m2.e("FTPP.FinderThumbPlayerProxy", "Failed to init post processor", null);
            this.f425107e.invoke();
        }
        return oh5.f0.f319900a;
    }
}
