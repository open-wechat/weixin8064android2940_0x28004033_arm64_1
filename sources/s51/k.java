package s51;

import java.util.LinkedList;
import oh5.f0;

/* loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f351924d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(LinkedList linkedList) {
        super(1);
        this.f351924d = linkedList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = (String) obj;
        if (!(str == null || str.length() == 0)) {
            this.f351924d.add(str);
        }
        return f0.f319900a;
    }
}
