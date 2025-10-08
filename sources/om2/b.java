package om2;

import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class b extends lm2.l {

    /* renamed from: e, reason: collision with root package name */
    public final e30 f320906e;

    /* renamed from: f, reason: collision with root package name */
    public final String f320907f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e30 draftItem) {
        super("draft_" + draftItem.field_localId);
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        this.f320906e = draftItem;
        this.f320907f = "Finder.FinderDraftSuccessStage";
    }

    @Override // lm2.g
    public int a() {
        return 100;
    }

    @Override // lm2.a
    public void c() {
        m2.j(this.f320907f, "succ, localId:" + this.f320906e.field_localId, null);
    }
}
