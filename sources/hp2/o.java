package hp2;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderMediaExtra;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import im2.s0;
import java.util.ArrayList;
import java.util.LinkedList;
import vi2.a5;
import wq4.az0;
import wq4.bf2;
import wq4.es0;
import wq4.lv0;
import wq4.of2;
import wq4.q04;
import wq4.sw0;
import wq4.td2;
import wq4.uu0;
import wq4.vt2;

/* loaded from: classes2.dex */
public final class o {
    public final boolean A;
    public final int B;
    public final String C;
    public long D;
    public long E;
    public FinderItem F;
    public int G;
    public boolean H;
    public FinderJumpInfo I;

    /* renamed from: J */
    public final of2 f264199J;
    public az0 K;
    public final ArrayList L;
    public final ArrayList M;
    public final String N;
    public final String O;
    public final vt2 P;
    public final String Q;
    public final boolean R;
    public final FinderJumpInfo S;
    public final boolean T;
    public final int U;
    public final double V;
    public FinderItem W;
    public LinkedList X;
    public LinkedList Y;

    /* renamed from: a */
    public final Intent f264200a;

    /* renamed from: b */
    public final String f264201b;

    /* renamed from: c */
    public final Bundle f264202c;

    /* renamed from: d */
    public final long f264203d;

    /* renamed from: e */
    public Integer f264204e;

    /* renamed from: f */
    public ArrayList f264205f;

    /* renamed from: g */
    public final ArrayList f264206g;

    /* renamed from: h */
    public final byte[] f264207h;

    /* renamed from: i */
    public ArrayList f264208i;

    /* renamed from: j */
    public ArrayList f264209j;

    /* renamed from: k */
    public final ArrayList f264210k;

    /* renamed from: l */
    public final int f264211l;

    /* renamed from: m */
    public bf2 f264212m;

    /* renamed from: n */
    public final boolean f264213n;

    /* renamed from: o */
    public final Rect f264214o;

    /* renamed from: p */
    public boolean f264215p;

    /* renamed from: q */
    public final byte[] f264216q;

    /* renamed from: r */
    public final String f264217r;

    /* renamed from: s */
    public final byte[] f264218s;

    /* renamed from: t */
    public final String f264219t;

    /* renamed from: u */
    public final String f264220u;

    /* renamed from: v */
    public final String f264221v;

    /* renamed from: w */
    public final String f264222w;

    /* renamed from: x */
    public final boolean f264223x;

    /* renamed from: y */
    public final long f264224y;

    /* renamed from: z */
    public final boolean f264225z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:392:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x03ee  */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public o(android.content.Intent r18) {
        /*
            Method dump skipped, instructions count: 1259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hp2.o.<init>(android.content.Intent):void");
    }

    public static void a(o oVar, ArrayList arrayList, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i16 = 9;
        }
        oVar.getClass();
        if (i16 <= 0 || arrayList.size() == 0 || arrayList.size() <= i16) {
            return;
        }
        m2.j(oVar.f264201b, "checkListSize: list size = " + arrayList.size() + ", maxSize = " + i16, null);
        while (arrayList.size() > i16 && ph5.h0.D(arrayList) != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x009c A[PHI: r3
  0x009c: PHI (r3v46 long) = (r3v2 long), (r3v47 long) binds: [B:66:0x006f, B:71:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long b(android.app.Activity r19, java.lang.String r20, hp2.q0 r21, java.util.ArrayList r22, wq4.td2 r23, java.util.LinkedList r24, long r25, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 823
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hp2.o.b(android.app.Activity, java.lang.String, hp2.q0, java.util.ArrayList, wq4.td2, java.util.LinkedList, long, java.lang.String):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:273:0x023d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final im2.s0 c(hp2.q0 r35, java.lang.String r36, java.util.ArrayList r37, vi2.a5 r38, wq4.td2 r39, java.util.LinkedList r40, long r41) {
        /*
            Method dump skipped, instructions count: 669
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hp2.o.c(hp2.q0, java.lang.String, java.util.ArrayList, vi2.a5, wq4.td2, java.util.LinkedList, long):im2.s0");
    }

    public final FinderItem d(Activity context, String desc, q0 uploadData, boolean z16, ArrayList arrayList, td2 td2Var, sw0 sw0Var, LinkedList jumpInfoList, long j16) {
        uu0 uu0VarJ;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(uploadData, "uploadData");
        kotlin.jvm.internal.o.g(jumpInfoList, "jumpInfoList");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        s0 s0VarC = c(uploadData, desc, arrayList, (a5) zVar.a((AppCompatActivity) context).a(a5.class), td2Var, jumpInfoList, j16);
        s0VarC.f271050z = sw0Var;
        s0VarC.A = h();
        s0VarC.O = f();
        lv0 lv0Var = new lv0();
        byte[] bArrE = e();
        if (bArrE != null) {
            lv0Var.parseFrom(bArrE);
        }
        s0VarC.B = lv0Var;
        byte[] byteArray = this.f264202c.getByteArray("VIDEO_COVER_INFO_WRAP");
        if (byteArray != null) {
            uu0VarJ = new uu0();
            uu0VarJ.parseFrom(byteArray);
        } else {
            uu0VarJ = null;
        }
        if (uu0VarJ == null) {
            uu0VarJ = j();
        }
        s0VarC.C = uu0VarJ;
        return km2.b.f291479a.s(s0VarC, z16);
    }

    public final byte[] e() {
        FinderObject feedObject;
        FinderObjectDesc objectDesc;
        es0 client_draft_ext_info;
        lv0 lv0Var;
        Bundle bundle = this.f264202c;
        if (bundle.containsKey("VIDEO_COVER_CROP_MODEL")) {
            return bundle.getByteArray("VIDEO_COVER_CROP_MODEL");
        }
        FinderItem finderItem = this.F;
        if (finderItem == null || (feedObject = finderItem.getFeedObject()) == null || (objectDesc = feedObject.getObjectDesc()) == null || (client_draft_ext_info = objectDesc.getClient_draft_ext_info()) == null || (lv0Var = (lv0) client_draft_ext_info.getCustom(3)) == null) {
            return null;
        }
        return lv0Var.toByteArray();
    }

    public final int f() {
        FinderObject feedObject;
        FinderObjectDesc objectDesc;
        es0 client_draft_ext_info;
        Intent intent = this.f264200a;
        if (intent.hasExtra("key_cover_select_source")) {
            return intent.getIntExtra("key_cover_select_source", 0);
        }
        FinderItem finderItem = this.F;
        if (finderItem == null || (feedObject = finderItem.getFeedObject()) == null || (objectDesc = feedObject.getObjectDesc()) == null || (client_draft_ext_info = objectDesc.getClient_draft_ext_info()) == null) {
            return 0;
        }
        return client_draft_ext_info.getInteger(17);
    }

    public final int g() {
        LinkedList<q04> mediaList;
        q04 q04Var;
        Bundle bundle = this.f264202c;
        if (bundle.containsKey("VIDEO_COVER_STYLE")) {
            return bundle.getInt("VIDEO_COVER_STYLE", 0);
        }
        FinderItem finderItem = this.F;
        if (finderItem == null || (mediaList = finderItem.getMediaList()) == null || (q04Var = (q04) ph5.n0.X(mediaList)) == null) {
            return 0;
        }
        return q04Var.getInteger(51);
    }

    public final long h() {
        FinderObject feedObject;
        FinderObjectDesc objectDesc;
        es0 client_draft_ext_info;
        Bundle bundle = this.f264202c;
        if (bundle.containsKey("VIDEO_COVER_TIME_MS")) {
            return bundle.getLong("VIDEO_COVER_TIME_MS", 0L);
        }
        FinderItem finderItem = this.F;
        if (finderItem == null || (feedObject = finderItem.getFeedObject()) == null || (objectDesc = feedObject.getObjectDesc()) == null || (client_draft_ext_info = objectDesc.getClient_draft_ext_info()) == null) {
            return 0L;
        }
        return (long) client_draft_ext_info.getFloat(2);
    }

    public final String i() {
        q04 q04Var;
        String stringExtra = this.f264200a.getStringExtra("VIDEO_COVER_URL");
        if (!(stringExtra == null || stringExtra.length() == 0)) {
            return stringExtra;
        }
        LinkedList linkedList = this.Y;
        if (linkedList == null || (q04Var = (q04) ph5.n0.X(linkedList)) == null) {
            return null;
        }
        return q04Var.getString(16);
    }

    public final uu0 j() {
        FinderObject feedObject;
        FinderObjectDesc objectDesc;
        es0 client_draft_ext_info;
        FinderObject feedObject2;
        FinderObjectDesc objectDesc2;
        FinderMediaExtra mediaExtra;
        uu0 uu0Var = new uu0();
        FinderItem finderItem = this.F;
        LinkedList list = null;
        uu0Var.set(0, (finderItem == null || (feedObject2 = finderItem.getFeedObject()) == null || (objectDesc2 = feedObject2.getObjectDesc()) == null || (mediaExtra = objectDesc2.getMediaExtra()) == null) ? null : mediaExtra.getCover_url_word());
        FinderItem finderItem2 = this.F;
        if (finderItem2 != null && (feedObject = finderItem2.getFeedObject()) != null && (objectDesc = feedObject.getObjectDesc()) != null && (client_draft_ext_info = objectDesc.getClient_draft_ext_info()) != null) {
            list = client_draft_ext_info.getList(4);
        }
        uu0Var.set(1, list);
        return uu0Var;
    }

    public final FinderItem k() {
        FinderItem finderItem = this.W;
        return finderItem == null ? this.F : finderItem;
    }

    public final String l() {
        q04 q04Var;
        String stringExtra = this.f264200a.getStringExtra("VIDEO_FULL_COVER_URL");
        if (!(stringExtra == null || stringExtra.length() == 0)) {
            return stringExtra;
        }
        LinkedList linkedList = this.Y;
        if (linkedList == null || (q04Var = (q04) ph5.n0.X(linkedList)) == null) {
            return null;
        }
        return q04Var.getString(41);
    }

    public final LinkedList m() {
        LinkedList linkedList = this.X;
        return linkedList == null ? this.Y : linkedList;
    }

    public final String n() {
        q04 q04Var;
        String string;
        Intent intent = this.f264200a;
        if (intent.hasExtra("VIDEO_SHARE_COVER_URL")) {
            string = intent.getStringExtra("VIDEO_SHARE_COVER_URL");
            if (string == null) {
                return "";
            }
        } else {
            LinkedList linkedList = this.Y;
            if (linkedList == null || (q04Var = (q04) ph5.n0.X(linkedList)) == null || (string = q04Var.getString(62)) == null) {
                return "";
            }
        }
        return string;
    }

    public final boolean o() {
        int i16 = this.U;
        return 60 == i16 || 61 == i16;
    }

    public final boolean p() {
        return 22 == this.U && this.R;
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q() {
        /*
            Method dump skipped, instructions count: 1145
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hp2.o.q():void");
    }
}
