package he2;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import md2.j4;
import qb2.a6;
import qb2.b7;
import qb2.fd;
import qb2.h8;
import qb2.ia;
import qb2.tc;
import qb2.vc;
import wq4.ak1;
import wq4.eb1;
import wq4.ku1;
import wq4.kw3;
import wq4.lw3;
import wq4.pp1;
import wq4.ry1;
import wq4.sc1;
import wq4.td1;
import wq4.tf1;
import wq4.th1;
import wq4.vc1;
import wq4.w75;
import wq4.xa1;
import wq4.xc1;
import wq4.yc1;
import x52.nl;

/* loaded from: classes3.dex */
public final class o0 {

    /* renamed from: a */
    public final ViewGroup f260861a;

    /* renamed from: b */
    public final vf f260862b;

    /* renamed from: c */
    public final int f260863c;

    /* renamed from: d */
    public final oh5.g f260864d;

    /* renamed from: e */
    public final oh5.g f260865e;

    /* renamed from: f */
    public final oh5.g f260866f;

    /* renamed from: g */
    public final oh5.g f260867g;

    /* renamed from: h */
    public boolean f260868h;

    /* renamed from: i */
    public ArrayList f260869i;

    /* renamed from: j */
    public boolean f260870j;

    public o0(ViewGroup bullet, vf plugin) {
        kotlin.jvm.internal.o.g(bullet, "bullet");
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f260861a = bullet;
        this.f260862b = plugin;
        this.f260863c = ((Number) ((o32.g) ((oh5.n) nl.D2).getValue()).p()).intValue();
        oh5.g gVarA = oh5.h.a(f0.f260795d);
        this.f260864d = gVarA;
        this.f260865e = oh5.h.a(m0.f260857d);
        this.f260866f = oh5.h.a(new n0(this));
        this.f260867g = oh5.h.a(new e0(this));
        ArrayList arrayList = new ArrayList();
        if (j4.f304079a.E() && ((Boolean) ((q32.a) ((oh5.n) nl.f420567u4).getValue()).p()).booleanValue()) {
            l lVar = l.f260848a;
            ku1 ku1Var = new ku1();
            ku1Var.set(3, 10005);
            th1 th1Var = new th1();
            LinkedList linkedList = new LinkedList();
            tf1 tf1Var = new tf1();
            tf1Var.set(0, 2);
            tf1Var.set(4, "45\u7ea7\u6765\u4e86");
            tf1Var.set(2, 45);
            linkedList.add(tf1Var);
            th1Var.set(11, linkedList);
            ku1Var.set(8, th1Var);
            arrayList.add(new vc(ku1Var));
            xa1 xa1Var = new xa1();
            xa1Var.set(1, 20078);
            th1 th1Var2 = new th1();
            FinderContact finderContact = new FinderContact();
            finderContact.setNickname("***");
            th1Var2.set(0, finderContact);
            LinkedList linkedList2 = new LinkedList();
            tf1 tf1Var2 = new tf1();
            tf1Var2.set(0, 10);
            tf1Var2.set(4, "\u795e\u79d8\u89c2\u4f17666");
            linkedList2.add(tf1Var2);
            th1Var2.set(11, linkedList2);
            xa1Var.set(13, th1Var2);
            arrayList.add(new h8(xa1Var));
            xa1 xa1Var2 = new xa1();
            xa1Var2.set(1, 20076);
            sc1 sc1Var = new sc1();
            kw3 kw3Var = new kw3();
            kw3Var.set(0, -1);
            kw3Var.set(2, 1);
            LinkedList linkedList3 = new LinkedList();
            lw3 lw3Var = new lw3();
            kotlin.jvm.internal.o.b(lw3Var.getString(0), "\u6d4b\u8bd5");
            lw3Var.set(1, "");
            lw3Var.set(2, 1);
            linkedList3.add(lw3Var);
            kw3Var.set(1, linkedList3);
            sc1Var.set(0, kw3Var);
            xa1Var2.set(4, new com.tencent.mm.protobuf.g(sc1Var.toByteArray()));
            arrayList.add(new h8(xa1Var2));
            xa1 xa1Var3 = new xa1();
            xa1Var3.set(1, 20118);
            td1 td1Var = new td1();
            td1Var.set(1, "\u9884\u7ea6\u4e86xxx\u6e38\u620f");
            td1Var.set(0, "test");
            xa1Var3.set(4, new com.tencent.mm.protobuf.g(td1Var.toByteArray()));
            arrayList.add(new a6(xa1Var3));
            ku1 ku1Var2 = new ku1();
            ku1Var2.set(3, 10005);
            th1 th1Var3 = new th1();
            LinkedList linkedList4 = new LinkedList();
            tf1 tf1Var3 = new tf1();
            tf1Var3.set(0, 4);
            tf1Var3.set(4, "\u7c89\u4e1d\u56e212\u7ea7\u6765\u4e86");
            tf1Var3.set(2, 12);
            linkedList4.add(tf1Var3);
            th1Var3.set(11, linkedList4);
            ku1Var2.set(8, th1Var3);
            arrayList.add(new vc(ku1Var2));
            ku1 ku1Var3 = new ku1();
            ku1Var3.set(3, 10005);
            th1 th1Var4 = new th1();
            LinkedList linkedList5 = new LinkedList();
            tf1 tf1Var4 = new tf1();
            tf1Var4.set(0, 2);
            tf1Var4.set(4, "2\u7ea7\u6765\u4e86");
            tf1Var4.set(2, 2);
            linkedList5.add(tf1Var4);
            th1Var4.set(11, linkedList5);
            ku1Var3.set(8, th1Var4);
            arrayList.add(new vc(ku1Var3));
            ku1 ku1Var4 = new ku1();
            ku1Var4.set(3, 10005);
            th1 th1Var5 = new th1();
            LinkedList linkedList6 = new LinkedList();
            tf1 tf1Var5 = new tf1();
            tf1Var5.set(0, 2);
            tf1Var5.set(4, "55\u7ea7\u6765\u4e86");
            tf1Var5.set(2, 55);
            linkedList6.add(tf1Var5);
            th1Var5.set(11, linkedList6);
            ku1Var4.set(8, th1Var5);
            arrayList.add(new vc(ku1Var4));
            ku1 ku1Var5 = new ku1();
            ku1Var5.set(3, 10005);
            th1 th1Var6 = new th1();
            LinkedList linkedList7 = new LinkedList();
            tf1 tf1Var6 = new tf1();
            tf1Var6.set(0, 2);
            tf1Var6.set(4, "65\u7ea7\u6765\u4e86");
            tf1Var6.set(2, 65);
            linkedList7.add(tf1Var6);
            th1Var6.set(11, linkedList7);
            FinderContact finderContact2 = new FinderContact();
            finderContact2.setNickname("I am 65");
            th1Var6.set(0, finderContact2);
            ku1Var5.set(8, th1Var6);
            arrayList.add(new vc(ku1Var5));
            ku1 ku1Var6 = new ku1();
            ku1Var6.set(3, 10012);
            th1 th1Var7 = new th1();
            FinderContact finderContact3 = new FinderContact();
            finderContact3.setNickname("\u8d2d\u7269\u7528\u6237A ");
            th1Var7.set(0, finderContact3);
            ku1Var6.set(8, th1Var7);
            arrayList.add(new vc(ku1Var6));
            ku1 ku1Var7 = new ku1();
            ku1Var7.set(3, 10005);
            th1 th1Var8 = new th1();
            FinderContact finderContact4 = new FinderContact();
            finderContact4.setNickname("\u4ed8\u8d39\u7528\u6237A ");
            th1Var8.set(0, finderContact4);
            ku1Var7.set(8, th1Var8);
            pp1 pp1Var = new pp1();
            pp1Var.set(0, 2);
            ku1Var7.set(10, new com.tencent.mm.protobuf.g(pp1Var.toByteArray()));
            arrayList.add(new vc(ku1Var7));
            ku1 ku1Var8 = new ku1();
            ku1Var8.set(3, 10005);
            th1 th1Var9 = new th1();
            LinkedList linkedList8 = new LinkedList();
            tf1 tf1Var7 = new tf1();
            tf1Var7.set(0, 8);
            tf1Var7.set(4, "\u9690\u8eab53\u7ea7\u6765\u4e86");
            linkedList8.add(tf1Var7);
            tf1 tf1Var8 = new tf1();
            tf1Var8.set(0, 2);
            tf1Var8.set(4, "\u9690\u8eab53\u7ea7\u6765\u4e86");
            tf1Var8.set(2, 53);
            linkedList8.add(tf1Var8);
            th1Var9.set(11, linkedList8);
            ku1Var8.set(8, th1Var9);
            arrayList.add(new vc(ku1Var8));
            ku1 ku1Var9 = new ku1();
            ku1Var9.set(3, 10005);
            th1 th1Var10 = new th1();
            LinkedList linkedList9 = new LinkedList();
            tf1 tf1Var9 = new tf1();
            tf1Var9.set(0, 2);
            tf1Var9.set(4, "\u6d4b\u8bd5\u6570\u636e\u6700\u540e\u4e00\u4e2aend\u7ea7\u6765\u4e86");
            tf1Var9.set(2, 100);
            linkedList9.add(tf1Var9);
            th1Var10.set(11, linkedList9);
            FinderContact finderContact5 = new FinderContact();
            finderContact5.setNickname("100\u7ea7\u5927\u4f6c");
            th1Var10.set(0, finderContact5);
            ku1Var9.set(8, th1Var10);
            arrayList.add(new vc(ku1Var9));
            ak1 ak1Var = new ak1();
            ak1Var.set(0, new LinkedList());
            LinkedList list = ak1Var.getList(0);
            w75 w75Var = new w75();
            w75Var.set(0, "http://wxapp.tc.qq.com/251/20350/stodownload?m=3160625468244fa280ab0f75cc3d983d&filekey=30340201010420301e020200fb0402535a04103160625468244fa280ab0f75cc3d983d02022809040d00000004627466730000000132&hy=SZ&storeid=5659501fa000782b5be6887ae000000fb00004f7e535a20efa151566414040&dotrans=0&bizid=1023");
            list.add(w75Var);
            LinkedList list2 = ak1Var.getList(0);
            w75 w75Var2 = new w75();
            w75Var2.set(0, "http://wxapp.tc.qq.com/251/20350/stodownload?m=3160625468244fa280ab0f75cc3d983d&filekey=30340201010420301e020200fb0402535a04103160625468244fa280ab0f75cc3d983d02022809040d00000004627466730000000132&hy=SZ&storeid=5659501fa000782b5be6887ae000000fb00004f7e535a20efa151566414040&dotrans=0&bizid=1023");
            list2.add(w75Var2);
            ak1Var.set(1, "testtesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttest");
            xa1 xa1Var4 = new xa1();
            xa1Var4.set(1, 1000067);
            xa1Var4.set(4, new com.tencent.mm.protobuf.g(ak1Var.toByteArray()));
            arrayList.add(new qb2.j(xa1Var4));
            xa1 xa1Var5 = new xa1();
            xa1Var5.set(1, 1000068);
            pp1 pp1Var2 = new pp1();
            pp1Var2.set(1, "\u4f60\u4ee5\u300c\u738b\u51ef\u745e\u300d\u7684\u8eab\u4efd\u8fdb\u5165\u76f4\u64ad\u95f4");
            xa1Var5.set(4, new com.tencent.mm.protobuf.g(pp1Var2.toByteArray()));
            arrayList.add(new ia(xa1Var5));
            xa1 xa1Var6 = new xa1();
            xa1Var6.set(1, 20101);
            xc1 xc1Var = new xc1();
            xc1Var.getInteger(0);
            kotlin.jvm.internal.o.b(xc1Var.getString(1), "[\u6d4b\u8bd5]\u76f4\u64ad\u95f4\u8bc4\u8bba\u533a\u9876\u90e8\u901a\u7528\u6d88\u606f\u76f4\u64ad\u95f4\u8bc4\u8bba\u533a\u9876\u90e8\u901a\u7528\u6d88\u606f");
            xa1Var6.set(4, new com.tencent.mm.protobuf.g(xc1Var.toByteArray()));
            arrayList.add(new h8(xa1Var6));
            xa1 xa1Var7 = new xa1();
            xa1Var7.set(1, 20120);
            eb1 eb1Var = new eb1();
            eb1Var.set(0, 2);
            ry1 ry1Var = new ry1();
            ry1Var.set(10, "\u65b0\u4eba\u6210\u957f\u4efb\u52a1");
            eb1Var.set(1, ry1Var);
            xa1Var7.set(4, j42.b.a(eb1Var));
            arrayList.add(new tc(xa1Var7));
            th1 th1Var11 = new th1();
            FinderContact finderContact6 = new FinderContact();
            finderContact6.setNickname("\u6d4b\u8bd5");
            th1Var11.set(0, finderContact6);
            xa1 xa1Var8 = new xa1();
            xa1Var8.set(13, th1Var11);
            xa1Var8.set(1, 20078);
            vc1 vc1Var = new vc1();
            vc1Var.set(1, "\u5173\u6ce8\u4e86\u4e3b\u64ad");
            vc1Var.set(2, 0);
            xa1Var8.set(4, j42.b.a(vc1Var));
            arrayList.add(new b7(xa1Var8));
            xa1 xa1Var9 = new xa1();
            xa1Var9.set(13, th1Var11);
            xa1Var9.set(1, 20122);
            vc1 vc1Var2 = new vc1();
            vc1Var2.set(1, "\u8d5e\u4e86\u76f4\u64ad");
            vc1Var2.set(2, 0);
            xa1Var9.set(4, j42.b.a(vc1Var2));
            arrayList.add(new b7(xa1Var9));
            xa1 xa1Var10 = new xa1();
            xa1Var10.set(13, th1Var11);
            xa1Var10.set(1, 20125);
            yc1 yc1Var = new yc1();
            yc1Var.set(0, 1);
            yc1Var.set(1, "\u5206\u4eab\u4e86\u76f4\u64ad");
            yc1Var.set(2, 0);
            xa1Var10.set(4, j42.b.a(yc1Var));
            arrayList.add(new b7(xa1Var10));
            xa1 xa1Var11 = new xa1();
            xa1Var11.set(13, th1Var11);
            xa1Var11.set(1, 20125);
            yc1 yc1Var2 = new yc1();
            yc1Var2.set(0, 3);
            yc1Var2.set(1, "\u9884\u7ea6\u4e86\u4e0b\u4e00\u573a\u76f4\u64ad");
            yc1Var2.set(2, 0);
            xa1Var11.set(4, j42.b.a(yc1Var2));
            arrayList.add(new b7(xa1Var11));
            ku1 ku1Var10 = new ku1();
            ku1Var10.set(3, 10005);
            th1 th1Var12 = new th1();
            LinkedList linkedList10 = new LinkedList();
            tf1 tf1Var10 = new tf1();
            tf1Var10.set(0, 17);
            tf1Var10.set(4, "\u8d44\u6df1\u4e70\u5bb6");
            linkedList10.add(tf1Var10);
            tf1 tf1Var11 = new tf1();
            tf1Var11.set(0, 2);
            tf1Var11.set(4, "10\u7ea7");
            tf1Var11.set(2, 10);
            linkedList10.add(tf1Var11);
            th1Var12.set(11, linkedList10);
            ku1Var10.set(8, th1Var12);
            pp1 pp1Var3 = new pp1();
            pp1Var3.set(0, 4);
            pp1Var3.set(1, "\u8d44\u6df1\u4e70\u5bb6A \u6765\u4e86\uff0c\u4ed6\u5728\u4f60\u7684\u76f4\u64ad\u95f4\u4e70\u8fc77\u5355");
            ku1Var10.set(10, j42.b.a(pp1Var3));
            arrayList.add(new vc(ku1Var10));
            ku1 ku1Var11 = new ku1();
            ku1Var11.set(3, 10005);
            th1 th1Var13 = new th1();
            LinkedList linkedList11 = new LinkedList();
            tf1 tf1Var12 = new tf1();
            tf1Var12.set(0, 14);
            tf1Var12.set(4, "\u666e\u901a\u4e70\u5bb6");
            linkedList11.add(tf1Var12);
            tf1 tf1Var13 = new tf1();
            tf1Var13.set(0, 2);
            tf1Var13.set(4, "10\u7ea7");
            tf1Var13.set(2, 100);
            linkedList11.add(tf1Var13);
            th1Var13.set(11, linkedList11);
            ku1Var11.set(8, th1Var13);
            pp1 pp1Var4 = new pp1();
            pp1Var4.set(0, 3);
            pp1Var4.set(1, "\u666e\u901a\u4e70\u5bb6A \u6765\u4e86\uff0c\u4ed6\u5728\u4f60\u7684\u76f4\u64ad\u95f4\u4e70\u8fc73\u5355");
            ku1Var11.set(10, j42.b.a(pp1Var4));
            arrayList.add(new vc(ku1Var11));
            ku1 ku1Var12 = new ku1();
            ku1Var12.set(3, 10005);
            th1 th1Var14 = new th1();
            LinkedList linkedList12 = new LinkedList();
            tf1 tf1Var14 = new tf1();
            tf1Var14.set(0, 15);
            tf1Var14.set(4, "\u7c89\u4e1d");
            linkedList12.add(tf1Var14);
            tf1 tf1Var15 = new tf1();
            tf1Var15.set(0, 2);
            tf1Var15.set(4, "100\u7ea7");
            tf1Var15.set(2, 100);
            linkedList12.add(tf1Var15);
            th1Var14.set(11, linkedList12);
            ku1Var12.set(8, th1Var14);
            pp1 pp1Var5 = new pp1();
            pp1Var5.set(1, "100\u7ea7\u7c89\u4e1dA \u6765\u4e86");
            ku1Var12.set(10, j42.b.a(pp1Var5));
            arrayList.add(new vc(ku1Var12));
            ku1 ku1Var13 = new ku1();
            ku1Var13.set(3, 10005);
            th1 th1Var15 = new th1();
            LinkedList linkedList13 = new LinkedList();
            tf1 tf1Var16 = new tf1();
            tf1Var16.set(0, 15);
            tf1Var16.set(4, "\u7c89\u4e1d");
            linkedList13.add(tf1Var16);
            tf1 tf1Var17 = new tf1();
            tf1Var17.set(0, 2);
            tf1Var17.set(4, "10\u7ea7");
            tf1Var17.set(2, 10);
            linkedList13.add(tf1Var17);
            th1Var15.set(11, linkedList13);
            ku1Var13.set(8, th1Var15);
            pp1 pp1Var6 = new pp1();
            pp1Var6.set(1, "10\u7ea7\u7c89\u4e1dB \u6765\u4e86");
            ku1Var13.set(10, j42.b.a(pp1Var6));
            arrayList.add(new vc(ku1Var13));
            ku1 ku1Var14 = new ku1();
            ku1Var14.set(3, 10005);
            th1 th1Var16 = new th1();
            LinkedList linkedList14 = new LinkedList();
            tf1 tf1Var18 = new tf1();
            tf1Var18.set(0, 16);
            tf1Var18.set(4, "\u5e38\u770b");
            linkedList14.add(tf1Var18);
            tf1 tf1Var19 = new tf1();
            tf1Var19.set(0, 2);
            tf1Var19.set(4, "60\u7ea7");
            tf1Var19.set(2, 60);
            linkedList14.add(tf1Var19);
            th1Var16.set(11, linkedList14);
            ku1Var14.set(8, th1Var16);
            pp1 pp1Var7 = new pp1();
            pp1Var7.set(1, "A \u6765\u4e86\uff0c\u4ed6\u5e38\u770b\u4f60\u7684\u76f4\u64ad");
            ku1Var14.set(10, j42.b.a(pp1Var7));
            arrayList.add(new vc(ku1Var14));
            ku1 ku1Var15 = new ku1();
            ku1Var15.set(3, 10005);
            th1 th1Var17 = new th1();
            LinkedList linkedList15 = new LinkedList();
            tf1 tf1Var20 = new tf1();
            tf1Var20.set(0, 16);
            tf1Var20.set(4, "\u5e38\u770b");
            linkedList15.add(tf1Var20);
            tf1 tf1Var21 = new tf1();
            tf1Var21.set(0, 2);
            tf1Var21.set(4, "10\u7ea7");
            tf1Var21.set(2, 10);
            linkedList15.add(tf1Var21);
            th1Var17.set(11, linkedList15);
            ku1Var15.set(8, th1Var17);
            pp1 pp1Var8 = new pp1();
            pp1Var8.set(1, "10\u7ea7A \u6765\u4e86\uff0c\u4ed6\u5e38\u770b\u4f60\u7684\u76f4\u64ad");
            ku1Var15.set(10, j42.b.a(pp1Var8));
            arrayList.add(new vc(ku1Var15));
            if (arrayList.size() > 1) {
                ph5.g0.t(arrayList, new g0(this));
            }
        }
        this.f260869i = arrayList;
        m2.j("Finder.LiveCommentPlugin_BulletNew", "init " + hashCode() + ",liveId:" + ((zd2.x0) plugin.P0(zd2.x0.class)).f444317q.getLong(0) + " bullet:" + bullet.hashCode() + " isPagEnable:" + ((Boolean) ((oh5.n) gVarA).getValue()).booleanValue() + '!', null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:179:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int a(he2.o0 r14, qb2.fd r15) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: he2.o0.a(he2.o0, qb2.fd):int");
    }

    public final b0 b() {
        return (b0) ((oh5.n) this.f260867g).getValue();
    }

    public final void c(int i16) {
        StringBuilder sb6 = new StringBuilder("hideBulletComment source:");
        sb6.append(i16);
        sb6.append(",liveId:");
        sb6.append(((zd2.x0) this.f260862b.P0(zd2.x0.class)).f444317q.getLong(0));
        sb6.append(", container:");
        sb6.append(hashCode());
        sb6.append(" bullet:");
        ViewGroup viewGroup = this.f260861a;
        sb6.append(viewGroup.hashCode());
        sb6.append('!');
        m2.j("Finder.LiveCommentPlugin_BulletNew", sb6.toString(), null);
        e(false);
        viewGroup.setVisibility(4);
        b().l(i16);
    }

    public final void d(String str, List list) {
        if (!j4.f304079a.E() || list.isEmpty()) {
            return;
        }
        int size = list.size();
        StringBuilder sb6 = new StringBuilder();
        for (int i16 = 0; i16 < size; i16++) {
            fd fdVar = (fd) list.get(i16);
            sb6.append("content:" + fdVar.j() + ",seq:" + fdVar.l() + ",id:" + fdVar.e() + ",{msgHashCode:" + fdVar.hashCode() + ", msgType:" + fdVar.getType() + "} | ");
        }
        m2.j("Finder.LiveCommentPlugin_BulletNew", str + ' ' + ((Object) sb6), null);
    }

    public final void e(boolean z16) {
        m2.j("Finder.LiveCommentPlugin_BulletNew", hashCode() + " running:" + z16, null);
        this.f260868h = z16;
    }

    public final void f(List bulletCommentList, boolean z16) {
        kotlin.jvm.internal.o.g(bulletCommentList, "bulletCommentList");
        ah0.v.V(new l0(this, bulletCommentList, z16));
    }
}
