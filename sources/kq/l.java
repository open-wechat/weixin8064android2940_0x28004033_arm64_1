package kq;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collections;

/* loaded from: classes10.dex */
public class l implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f293527a;

    public l(n nVar) {
        this.f293527a = nVar;
    }

    @Override // kq.i
    public void onResult(int i16, String str) {
        n nVar = this.f293527a;
        if (i16 != 0) {
            nVar.a(i16, null);
            return;
        }
        m2.j("MicroMsg.EmojiUploadBackup", "backup: origin %s, gif %s", nVar.f293521a.field_md5, str);
        new jq.b(nVar.f293522b ? 1 : 0, 4, Collections.singletonList(str)).j().K(new m(nVar, str));
    }
}
