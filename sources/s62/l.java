package s62;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import qb2.fd;

/* loaded from: classes3.dex */
public final class l implements yp.p {

    /* renamed from: a */
    public final /* synthetic */ n f352210a;

    /* renamed from: b */
    public final /* synthetic */ IEmojiInfo f352211b;

    /* renamed from: c */
    public final /* synthetic */ fd f352212c;

    public l(n nVar, IEmojiInfo iEmojiInfo, fd fdVar) {
        this.f352210a = nVar;
        this.f352211b = iEmojiInfo;
        this.f352212c = fdVar;
    }

    @Override // yp.p
    public void a(boolean z16) {
        n nVar = this.f352210a;
        m2.j(nVar.f352217b, "[addMsgAfterEmojiLoaded] md5 = " + this.f352211b.getMd5() + ", success = " + z16, null);
        if (z16) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(this.f352212c);
            nVar.e(linkedList);
        }
    }
}
