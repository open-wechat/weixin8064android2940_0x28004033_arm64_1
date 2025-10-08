package gc4;

import java.util.Map;
import ph5.c1;

/* loaded from: classes.dex */
public final class i implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f237271a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f237272b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f237273c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f237274d;

    public i(String str, String str2, String str3, String str4) {
        this.f237271a = str;
        this.f237272b = str2;
        this.f237273c = str3;
        this.f237274d = str4;
    }

    @Override // tq1.a
    public final Map b(String str) {
        return c1.j(new oh5.l("behaviour_session_id", this.f237271a), new oh5.l("finder_context_id", this.f237272b), new oh5.l("finder_tab_context_id", this.f237273c), new oh5.l("comment_scene", this.f237274d));
    }
}
