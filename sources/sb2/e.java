package sb2;

import com.tencent.mm.plugin.finder.live.view.FinderLiveFoldTextView;

/* loaded from: classes3.dex */
public final class e extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d, reason: collision with root package name */
    public static final e f354466d = new e();

    public e() {
        super(5);
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) throws Exception {
        FinderLiveFoldTextView tv5 = (FinderLiveFoldTextView) obj;
        CharSequence content = (CharSequence) obj2;
        int iIntValue = ((Number) obj3).intValue();
        int iIntValue2 = ((Number) obj4).intValue();
        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
        kotlin.jvm.internal.o.g(tv5, "tv");
        kotlin.jvm.internal.o.g(content, "content");
        tv5.o(content, 5, iIntValue2, zBooleanValue, new d(iIntValue), true, true);
        return oh5.f0.f319900a;
    }
}
