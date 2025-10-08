package s01;

import oh5.f0;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final m f351320d = new m();

    public m() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String[] reportItems = (String[]) obj;
        kotlin.jvm.internal.o.g(reportItems, "reportItems");
        for (String str : reportItems) {
            ql3.f.INSTANCE.kvStat(33895, str);
        }
        return f0.f319900a;
    }
}
