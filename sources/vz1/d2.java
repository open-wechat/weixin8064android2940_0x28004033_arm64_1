package vz1;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import wq4.bl0;
import wq4.bm0;
import wq4.em0;
import wq4.hl0;
import wq4.il0;
import wq4.jl0;
import wq4.jm0;
import wq4.ll0;
import wq4.lm0;
import wq4.om2;
import wq4.sl0;
import wq4.tl0;
import wq4.um2;
import wq4.zk0;

/* loaded from: classes7.dex */
public class d2 extends gl.j3 implements zz.v {

    /* renamed from: u1 */
    public boolean f387299u1 = false;

    /* renamed from: v1 */
    public d2 f387300v1 = null;

    /* renamed from: w1 */
    public String f387301w1 = "";

    /* renamed from: x1 */
    public String f387302x1 = "";

    /* renamed from: y1 */
    public static final ht4.e0 f387297y1 = gl.j3.initAutoDBInfo(d2.class);

    /* renamed from: z1 */
    public static final c2 f387298z1 = new a2();
    public static final c2 A1 = new b2();

    public d2() {
        this.field_flag = -1;
        this.field_fromUser = "";
        this.field_toUser = "";
        this.field_id = -1;
        this.field_realChatName = "";
        this.field_sourceType = -1;
        this.field_updateTime = -1L;
        this.field_type = -1;
        this.field_updateSeq = -1;
        this.field_xml = "";
        this.field_itemStatus = 0;
        c1();
    }

    public static void G0(String str, c2 c2Var, il0 il0Var) {
        if (il0Var == null) {
            return;
        }
        c2Var.a(str + " ----loc item----");
        c2Var.a(str + "  lng: " + il0Var.f401687d);
        c2Var.a(str + "  lat: " + il0Var.f401689f);
        c2Var.a(str + "  scale: " + il0Var.f401691h);
        c2Var.a(str + "  label: " + il0Var.f401693m);
        c2Var.a(str + "  poiname: " + il0Var.f401695o);
    }

    public static void I0(String str, c2 c2Var, ll0 ll0Var) {
        if (ll0Var == null) {
            return;
        }
        c2Var.a(str + " ----noteInfoItem item----");
        c2Var.a(str + "  author: " + ll0Var.f404199d);
        c2Var.a(str + "  editor: " + ll0Var.f404200e);
    }

    public static void J0(String str, c2 c2Var, sl0 sl0Var) {
        if (sl0Var == null) {
            return;
        }
        c2Var.a(str + " ----product item----");
        c2Var.a(str + "  title: " + sl0Var.f409983d);
        c2Var.a(str + "  desc: " + sl0Var.f409985f);
        c2Var.a(str + "  thumbUrl: " + sl0Var.f409987h);
        c2Var.a(str + "  type: " + sl0Var.f409991o);
    }

    public static void K0(String str, c2 c2Var, em0 em0Var) {
        if (em0Var == null) {
            return;
        }
        c2Var.a(str + " ----tv item----");
        c2Var.a(str + "  title: " + em0Var.f398288d);
        c2Var.a(str + "  desc: " + em0Var.f398290f);
        c2Var.a(str + "  thumbUrl: " + em0Var.f398292h);
    }

    public static void L0(String str, c2 c2Var, lm0 lm0Var) {
        if (lm0Var == null) {
            return;
        }
        c2Var.a(str + " ----url item----");
        c2Var.a(str + "  title: " + lm0Var.f404218d);
        c2Var.a(str + "  desc: " + lm0Var.f404220f);
        c2Var.a(str + "  cleanUrl: " + lm0Var.f404222h);
        c2Var.a(str + "  thumbUrl: " + lm0Var.f404224m);
        c2Var.a(str + "  opencache: " + lm0Var.f404226o);
        c2Var.a(str + "  topstory: " + lm0Var.f404232u);
    }

    /* JADX WARN: Removed duplicated region for block: B:768:0x08fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String O0(vz1.d2 r20) {
        /*
            Method dump skipped, instructions count: 3095
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vz1.d2.O0(vz1.d2):java.lang.String");
    }

    public boolean D0() {
        return (this.field_favProto.f410852w & 2) != 0;
    }

    /* renamed from: E0 */
    public d2 clone() {
        d2 d2Var = new d2();
        d2Var.field_favProto = this.field_favProto;
        d2Var.field_sourceId = this.field_sourceId;
        d2Var.field_edittime = this.field_edittime;
        d2Var.field_ext = this.field_ext;
        d2Var.field_flag = this.field_flag;
        d2Var.field_fromUser = this.field_fromUser;
        d2Var.field_id = this.field_id;
        d2Var.field_itemStatus = this.field_itemStatus;
        d2Var.field_localId = this.field_localId;
        d2Var.field_localSeq = this.field_localSeq;
        d2Var.field_realChatName = this.field_realChatName;
        d2Var.field_tagProto = this.field_tagProto;
        d2Var.field_sourceCreateTime = this.field_sourceCreateTime;
        d2Var.field_updateSeq = this.field_updateSeq;
        d2Var.field_toUser = this.field_toUser;
        d2Var.field_updateTime = this.field_updateTime;
        d2Var.field_type = this.field_type;
        d2Var.field_xml = this.field_xml;
        d2Var.field_datatotalsize = this.field_datatotalsize;
        d2Var.f387299u1 = this.f387299u1;
        d2Var.f387300v1 = this.f387300v1;
        d2Var.f387301w1 = this.f387301w1;
        return d2Var;
    }

    public final void F0(String str, c2 c2Var) {
        c2Var.a("----dump favitem from[" + str + "] beg----");
        StringBuilder sb6 = new StringBuilder("type: ");
        sb6.append(this.field_type);
        c2Var.a(sb6.toString());
        c2Var.a("favId: " + this.field_id);
        c2Var.a("localId: " + this.field_localId);
        c2Var.a("itemStatus: " + this.field_itemStatus);
        c2Var.a("localSeq: " + this.field_localSeq);
        c2Var.a("updateSeq: " + this.field_updateSeq);
        c2Var.a("ctrlFlag: " + this.field_flag);
        c2Var.a("sourceId: " + this.field_sourceId);
        c2Var.a("sourceType: " + this.field_sourceType);
        c2Var.a("sourceCreateTime: " + this.field_sourceCreateTime);
        c2Var.a("updateTime: " + this.field_updateTime);
        c2Var.a("editTime: " + this.field_edittime);
        c2Var.a("fromuser: " + this.field_fromUser);
        c2Var.a("toUser: " + this.field_toUser);
        c2Var.a("realChatName: " + this.field_realChatName);
        if (this.field_favProto != null) {
            c2Var.a("remarktime: " + this.field_favProto.f410850u);
            c2Var.a("dataitemCount: " + this.field_favProto.f410838f.size());
            if (this.field_favProto.f410836d != null) {
                c2Var.a(" ----source item----");
                bm0 bm0Var = this.field_favProto.f410836d;
                c2Var.a("  sourceType: " + bm0Var.f395703d);
                c2Var.a("  fromUser: " + bm0Var.f395705f);
                c2Var.a("  toUser: " + bm0Var.f395707h);
                c2Var.a("  sourceId: " + bm0Var.f395709m);
                c2Var.a("  realChatName: " + bm0Var.f395711o);
                c2Var.a("  createTime: " + bm0Var.f395713q);
                c2Var.a("  msgId: " + bm0Var.f395715s);
                c2Var.a("  eventId: " + bm0Var.f395717u);
                c2Var.a("  appId: " + bm0Var.f395719w);
                c2Var.a("  link: " + bm0Var.f395721y);
                c2Var.a("  mediaId: " + bm0Var.A);
                c2Var.a("  brandId: " + bm0Var.B);
            }
            Iterator it = this.field_favProto.f410838f.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                zk0 zk0Var = (zk0) it.next();
                StringBuilder sb7 = new StringBuilder(" ----data item ");
                int i17 = i16 + 1;
                sb7.append(i16);
                sb7.append("----");
                c2Var.a(sb7.toString());
                c2Var.a("  dataId: " + zk0Var.T);
                c2Var.a("  dataType: " + zk0Var.I);
                c2Var.a("  dataSouceId: " + zk0Var.f416091l1);
                StringBuilder sb8 = new StringBuilder("  desc: ");
                boolean zB = c2Var.b();
                String strG1 = zk0Var.f416081f;
                if (!com.tencent.mm.sdk.platformtools.m2.k() && zB) {
                    strG1 = x8.G1(strG1);
                }
                sb8.append(strG1);
                c2Var.a(sb8.toString());
                c2Var.a("  svrDataStatus: " + zk0Var.f416116w1);
                c2Var.a("  notCheckThumbCDN: " + zk0Var.f416112u1);
                c2Var.a("  cdnThumbUrl: " + zk0Var.f416085h);
                c2Var.a("  cdnThumbKey: " + zk0Var.f416093m);
                c2Var.a("  notCheckDataCDN: " + zk0Var.f416108s1);
                c2Var.a("  cdnDataUrl: " + zk0Var.f416107s);
                c2Var.a("  cdnDataKey: " + zk0Var.f416111u);
                c2Var.a("  cdnEncryVer: " + zk0Var.f416115w);
                c2Var.a("  fullmd5: " + zk0Var.M);
                c2Var.a("  head256md5: " + zk0Var.P);
                c2Var.a("  fullsize: " + zk0Var.R);
                c2Var.a("  thumbMd5: " + zk0Var.X);
                c2Var.a("  thumbHead256md5: " + zk0Var.Z);
                c2Var.a("  thumbfullsize: " + zk0Var.f416118x0);
                c2Var.a("  duration: " + zk0Var.f416120y);
                c2Var.a("  datafmt: " + zk0Var.K);
                c2Var.a("  streamWebUrl: " + zk0Var.A);
                c2Var.a("  streamDataUrl: " + zk0Var.C);
                c2Var.a("  streamLowBandUrl: " + zk0Var.E);
                c2Var.a("  ext: " + zk0Var.G);
                c2Var.a("  msgUuid: " + zk0Var.f416086h2);
                if (zk0Var.A1 != null) {
                    c2Var.a("  remarktime: " + zk0Var.A1.f394868o);
                    c2Var.a("  ctrlflag: " + zk0Var.A1.f394870q);
                    c2Var.a("  edittime: " + zk0Var.A1.f394872s);
                    if (zk0Var.A1.f394860d != null) {
                        c2Var.a("   ----data source item----");
                        bl0 bl0Var = zk0Var.A1.f394860d;
                        c2Var.a("    sourceType: " + bl0Var.f395662d);
                        c2Var.a("    fromUser: " + bl0Var.f395664f);
                        c2Var.a("    toUser: " + bl0Var.f395666h);
                        c2Var.a("    realChatName: " + bl0Var.f395670o);
                        c2Var.a("    createTime: " + bl0Var.f395672q);
                        c2Var.a("    msgId: " + bl0Var.f395674s);
                        c2Var.a("    eventId: " + bl0Var.f395676u);
                        c2Var.a("    appId: " + bl0Var.f395678w);
                        c2Var.a("    link: " + bl0Var.f395680y);
                        c2Var.a("    mediaId: " + bl0Var.A);
                        c2Var.a("    brandId: " + bl0Var.B);
                    }
                    G0("  ", c2Var, zk0Var.A1.f394861e);
                    L0("  ", c2Var, zk0Var.A1.f394862f);
                    J0("  ", c2Var, zk0Var.A1.f394863g);
                    K0("  ", c2Var, zk0Var.A1.f394864h);
                    I0("  ", c2Var, zk0Var.A1.f394874u);
                }
                i16 = i17;
            }
            G0("", c2Var, this.field_favProto.f410840h);
            L0("", c2Var, this.field_favProto.f410842m);
            J0("", c2Var, this.field_favProto.f410854y);
            K0("", c2Var, this.field_favProto.C);
            I0("  ", c2Var, this.field_favProto.G);
        }
        c2Var.a("----dump favitem end----");
    }

    public boolean P0() {
        return this.field_itemStatus == 10;
    }

    public boolean Q0() {
        return this.field_itemStatus == 7;
    }

    public boolean R0() {
        int i16 = this.field_itemStatus;
        return i16 == 15 || i16 == 16;
    }

    public boolean S0() {
        int i16 = this.field_itemStatus;
        return i16 == 3 || i16 == 6 || i16 == 11 || i16 == 14 || i16 == 16 || i16 == 18;
    }

    public boolean V0() {
        int i16 = this.field_itemStatus;
        return i16 == 1 || i16 == 4 || i16 == 9 || i16 == 12 || i16 == 13 || i16 == 15 || i16 == 17;
    }

    public boolean W0() {
        int i16 = this.field_itemStatus;
        return i16 == 12 || i16 == 13 || i16 == 14;
    }

    public Set Y0(Collection collection) {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.field_tagProto.f402530e);
        this.field_tagProto.f402530e.clear();
        if (collection != null && !collection.isEmpty()) {
            this.field_tagProto.f402530e.addAll(collection);
            hashSet.removeAll(collection);
        }
        return hashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:216:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x032b A[LOOP:1: B:233:0x0325->B:235:0x032b, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public vz1.d2 Z0(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 921
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vz1.d2.Z0(java.lang.String):vz1.d2");
    }

    public void c1() {
        this.field_favProto = new tl0();
        bm0 bm0Var = new bm0();
        bm0Var.g(1);
        this.field_favProto.o(bm0Var);
        this.field_favProto.s(new lm0());
        this.field_favProto.j(new jl0());
        this.field_favProto.i(new il0());
        this.field_favProto.m(new sl0());
        this.field_favProto.r(new em0());
        this.field_favProto.g(new um2());
        this.field_favProto.Q = new om2();
        this.field_favProto.c(-1);
        this.field_favProto.P = new hl0();
        this.field_tagProto = new jm0();
        this.field_favProto.k(new ll0());
    }

    @Override // gl.j3, ht4.f0
    public ht4.e0 getDBInfo() {
        return f387297y1;
    }

    public boolean y0() {
        return (this.field_favProto.f410852w & 1) != 0;
    }
}
