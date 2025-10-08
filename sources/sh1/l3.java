package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectContactUI;

/* loaded from: classes7.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f356301d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(SelectContactUI selectContactUI) {
        super(1);
        this.f356301d = selectContactUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String username = (String) obj;
        kotlin.jvm.internal.o.g(username, "username");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "onMoreIconClicked, username=".concat(username), null);
        com.tencent.mm.plugin.backup.roambackup.z1.b(com.tencent.mm.plugin.backup.roambackup.z1.f87555a, this.f356301d.f87445x, 3L, null, 4, null);
        return oh5.f0.f319900a;
    }
}
