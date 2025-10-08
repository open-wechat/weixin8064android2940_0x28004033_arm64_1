package xm2;

import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import java.util.HashSet;

/* loaded from: classes14.dex */
public final class n6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f425085d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(di5.a aVar) {
        super(1);
        this.f425085d = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            HashSet hashSet = FinderThumbPlayerProxy.R1;
        } else {
            HashSet hashSet2 = FinderThumbPlayerProxy.R1;
            com.tencent.mm.sdk.platformtools.m2.e("FTPP.FinderThumbPlayerProxy", "Failed to create post processor holder", null);
            this.f425085d.invoke();
        }
        return oh5.f0.f319900a;
    }
}
