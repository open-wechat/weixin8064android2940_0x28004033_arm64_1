package om2;

import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class c extends lm2.n {

    /* renamed from: e, reason: collision with root package name */
    public final e30 f320909e;

    /* renamed from: f, reason: collision with root package name */
    public final int f320910f;

    /* renamed from: g, reason: collision with root package name */
    public final String f320911g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e30 draftItem, int i16) {
        super("draft_" + draftItem.field_localId);
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        this.f320909e = draftItem;
        this.f320910f = i16;
        this.f320911g = "Finder.FinderDraftWaitStage";
    }

    @Override // lm2.g
    public int a() {
        return 100;
    }

    @Override // lm2.a
    public void c() {
        m2.j(this.f320911g, "wait, reason:" + this.f320910f + ", localId:" + this.f320909e.field_localId, null);
    }
}
