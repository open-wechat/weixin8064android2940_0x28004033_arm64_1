package rt2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class o extends c implements z0 {

    /* renamed from: f, reason: collision with root package name */
    public final String f349495f;

    /* renamed from: g, reason: collision with root package name */
    public di5.a f349496g;

    /* renamed from: h, reason: collision with root package name */
    public int f349497h;

    /* renamed from: i, reason: collision with root package name */
    public di5.a f349498i;

    /* renamed from: m, reason: collision with root package name */
    public di5.p f349499m;

    /* renamed from: n, reason: collision with root package name */
    public final List f349500n;

    /* renamed from: o, reason: collision with root package name */
    public String f349501o;

    /* renamed from: p, reason: collision with root package name */
    public ht2.b f349502p;

    /* renamed from: q, reason: collision with root package name */
    public gt2.e0 f349503q;

    /* renamed from: r, reason: collision with root package name */
    public gt2.s f349504r;

    /* renamed from: s, reason: collision with root package name */
    public gt2.n f349505s;

    /* renamed from: t, reason: collision with root package name */
    public final l f349506t;

    /* renamed from: u, reason: collision with root package name */
    public final k f349507u;

    /* renamed from: v, reason: collision with root package name */
    public final m f349508v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f349495f = "MicroMsg.AlbumQueryMediaUIC";
        this.f349497h = -1;
        this.f349500n = new ArrayList();
        this.f349501o = "";
        this.f349506t = new l(this, activity);
        this.f349507u = new k(this);
        this.f349508v = new m(this);
    }

    public final ht2.b L3(List list, String str, String str2) {
        Object next;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ht2.b bVar = (ht2.b) next;
            if (kotlin.jvm.internal.o.b(bVar.f264803a, str) && (kotlin.jvm.internal.o.b(str2, "") || kotlin.jvm.internal.o.b(str2, bVar.f264805c))) {
                break;
            }
        }
        ht2.b bVar2 = (ht2.b) next;
        return bVar2 == null ? (ht2.b) list.get(0) : bVar2;
    }

    public final String M3() {
        String str;
        ht2.b bVar = this.f349502p;
        return (bVar == null || (str = bVar.f264803a) == null) ? "" : str;
    }

    public void N3(String folderName, boolean z16, String targetBucketId) {
        kotlin.jvm.internal.o.g(folderName, "folderName");
        kotlin.jvm.internal.o.g(targetBucketId, "targetBucketId");
        ht2.b bVarL3 = L3(this.f349500n, folderName, targetBucketId);
        di5.a aVar = this.f349496g;
        qt2.a aVar2 = aVar != null ? (qt2.a) aVar.invoke() : null;
        String str = this.f349495f;
        if (aVar2 == null) {
            m2.e(str, "switchFolderByName: adapter null", null);
            return;
        }
        if (z16) {
            this.f349502p = bVarL3;
        }
        di5.p pVar = this.f349499m;
        if (pVar != null) {
        }
        m2.j(str, "switchFolderByName: " + bVarL3.f264805c + ", targetBucketId=" + targetBucketId + ", media size=" + bVarL3.f264804b.size(), null);
    }
}
