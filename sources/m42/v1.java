package m42;

import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.y2;

/* loaded from: classes9.dex */
public final class v1 {

    /* renamed from: a */
    public final g1 f302402a;

    /* renamed from: b */
    public final q3 f302403b;

    /* renamed from: c */
    public final String f302404c;

    /* renamed from: d */
    public final oh5.g f302405d;

    /* renamed from: e */
    public final String f302406e;

    /* renamed from: f */
    public final oh5.g f302407f;

    /* renamed from: g */
    public final oh5.g f302408g;

    /* renamed from: h */
    public final oh5.g f302409h;

    /* renamed from: i */
    public final y2 f302410i;

    /* renamed from: j */
    public int f302411j;

    /* renamed from: k */
    public int f302412k;

    /* renamed from: l */
    public int f302413l;

    public v1(g1 manager, q3 handler, String findTabPreferenceKey, int i16, kotlin.jvm.internal.i iVar) {
        findTabPreferenceKey = (i16 & 4) != 0 ? "album_dyna_photo_ui_title" : findTabPreferenceKey;
        kotlin.jvm.internal.o.g(manager, "manager");
        kotlin.jvm.internal.o.g(handler, "handler");
        kotlin.jvm.internal.o.g(findTabPreferenceKey, "findTabPreferenceKey");
        this.f302402a = manager;
        this.f302403b = handler;
        this.f302404c = findTabPreferenceKey;
        this.f302405d = oh5.h.a(q1.f302383d);
        this.f302406e = "FinderKaraInfoManager.Sns";
        this.f302407f = oh5.h.a(o1.f302369d);
        this.f302408g = oh5.h.a(p1.f302372d);
        this.f302409h = oh5.h.a(u1.f302398d);
        this.f302410i = y2.USERINFO_FINDER_KARA_SNS_LAST_EXIT_STRING_SYNC;
        handler.post(new n1(this));
    }

    public final a2 a() {
        return (a2) ((oh5.n) this.f302407f).getValue();
    }

    public final a2 b() {
        return (a2) ((oh5.n) this.f302408g).getValue();
    }

    public final a2 c() {
        return (a2) ((oh5.n) this.f302409h).getValue();
    }

    public String d() {
        Object objL = rg0.j1.u().d().l(68377, null);
        if (objL instanceof String) {
            return (String) objL;
        }
        return null;
    }

    public boolean e() {
        return (nt0.w1.o() & 32768) == 0;
    }
}
