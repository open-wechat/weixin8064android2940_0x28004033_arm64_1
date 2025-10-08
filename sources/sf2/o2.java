package sf2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.jp1;
import wq4.q04;

/* loaded from: classes2.dex */
public class o2 extends r1 {

    /* renamed from: p */
    public static final n2 f355499p = new n2(null);

    /* renamed from: i */
    public final FinderObject f355500i;

    /* renamed from: m */
    public final int f355501m;

    /* renamed from: n */
    public final FinderObject f355502n;

    /* renamed from: o */
    public int f355503o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(FinderObject finderItem, int i16) throws JSONException {
        super(FinderItem.Companion.a(finderItem, i16));
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        this.f355500i = finderItem;
        this.f355501m = i16;
        this.f355502n = getFeedObject().getFeedObject();
        getUdfKv().put("page_type", "profile_live_replay");
    }

    public final long Q1() {
        return this.f355502n.getId();
    }

    public final String R1() {
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        FinderObjectDesc objectDesc = this.f355502n.getObjectDesc();
        q04 q04VarI = (objectDesc == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) ph5.n0.X(media)) == null) ? null : cl2.z.i(finderMedia);
        if (q04VarI == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(q04VarI.getString(1));
        String string = q04VarI.getString(19);
        boolean z16 = x8.f182599a;
        if (string == null) {
            string = "";
        }
        sb6.append(string);
        String string2 = sb6.toString();
        return string2 == null ? "" : string2;
    }

    public final int S1() {
        LinkedList<FinderMedia> media;
        q04 q04Var;
        FinderObjectDesc objectDesc = this.f355502n.getObjectDesc();
        if (objectDesc == null || (media = objectDesc.getMedia()) == null || (q04Var = (q04) ph5.n0.X(cl2.z.h(media))) == null) {
            return 0;
        }
        return q04Var.getInteger(2);
    }

    public final int T1() {
        jp1 liveInfo = this.f355502n.getLiveInfo();
        if (liveInfo != null) {
            return liveInfo.getInteger(31);
        }
        return 0;
    }

    public final boolean U1() {
        return ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Zd(this.f355502n.getLiveInfo());
    }

    public final boolean V1() {
        boolean zW1 = W1();
        FinderObject finderObject = this.f355502n;
        if (zW1) {
            jp1 liveInfo = finderObject.getLiveInfo();
            if (liveInfo == null || liveInfo.getInteger(31) != 5) {
                return false;
            }
        } else if (finderObject.getPrivateFlag() != 1) {
            return false;
        }
        return true;
    }

    public final boolean W1() {
        return S1() == 9;
    }

    public final boolean X1() {
        zb5.i0 i0Var = (zb5.i0) bv4.n0.c(zb5.i0.class);
        FinderObject finderObject = this.f355502n;
        return ((v52.y4) i0Var).Ia(finderObject.getUsername(), finderObject.getLiveInfo());
    }

    @Override // com.tencent.mm.plugin.finder.model.BaseFinderFeed, com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        o2 o2Var = obj instanceof o2 ? (o2) obj : null;
        return (o2Var == null || o2Var.getItemId() <= 0 || o2Var.getItemId() != getItemId()) ? -1 : 0;
    }

    @Override // com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.c
    public long getItemId() {
        return getFeedObject().field_id == 0 ? getFeedObject().getLocalId() : getFeedObject().field_id;
    }

    @Override // com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.c
    public int h() {
        return S1();
    }

    public /* synthetic */ o2(FinderObject finderObject, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this(finderObject, (i17 & 2) != 0 ? 0 : i16);
    }
}
