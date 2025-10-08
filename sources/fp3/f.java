package fp3;

import a63.m;
import a63.n;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import dm.j;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import o53.r;
import oq4.l;
import rj.k;
import rn0.q;
import sn0.g0;
import wq4.ym3;
import xv.z;

/* loaded from: classes7.dex */
public class f extends n implements a {

    /* renamed from: n, reason: collision with root package name */
    public static final Map f232612n = new ConcurrentHashMap();

    /* renamed from: o, reason: collision with root package name */
    public static final Map f232613o = new ConcurrentHashMap();

    /* renamed from: p, reason: collision with root package name */
    public static final Map f232614p = new ConcurrentHashMap();

    /* renamed from: q, reason: collision with root package name */
    public static final j f232615q = new b();

    /* renamed from: e, reason: collision with root package name */
    public ProgressDialog f232616e;

    /* renamed from: f, reason: collision with root package name */
    public long f232617f;

    /* renamed from: g, reason: collision with root package name */
    public String f232618g;

    /* renamed from: h, reason: collision with root package name */
    public String f232619h;

    /* renamed from: i, reason: collision with root package name */
    public String f232620i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f232621m;

    public f(m mVar) {
        super(mVar);
        this.f232616e = null;
        this.f232621m = false;
    }

    public static void e(long j16, long j17, String str, String str2, String str3) {
        Object[] objArr = new Object[5];
        objArr[0] = Long.valueOf(j16);
        objArr[1] = Long.valueOf(j17);
        boolean z16 = x8.f182599a;
        objArr[2] = str == null ? "" : str;
        objArr[3] = str2 != null ? str2 : "";
        objArr[4] = x8.G1(str3);
        m2.j("MicroMsg.selectRecord.SysMsgTemplateLinkHandlerHistory", "gotoRecordDetailUI msgId:%s msgSvrId:%s sendUserName:%s talker:%s xml:%s", objArr);
        q qVarU = q.u(str3);
        if (qVarU == null) {
            m2.e("MicroMsg.selectRecord.SysMsgTemplateLinkHandlerHistory", "gotoRecordDetailUI content is null???", null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("message_id", j16);
        intent.putExtra("message_talker", str2);
        intent.putExtra("record_xml", qVarU.f347428g0);
        intent.putExtra("record_show_share", false);
        intent.putExtra("from_scene", 2);
        intent.putExtra("prePublishId", "msg_" + Long.toString(j17));
        intent.putExtra("preUsername", str);
        intent.putExtra("preChatName", str2);
        intent.putExtra("preChatTYPE", 2);
        l.j(a3.f181960a, "record", ".ui.RecordMsgDetailUI", intent, null);
    }

    public static boolean f(i8 i8Var) {
        g73.a aVar = new g73.a(i8Var.getMsgId(), i8Var.V0());
        Iterator it = ((ConcurrentHashMap) f232612n).entrySet().iterator();
        while (it.hasNext()) {
            ym3 ym3Var = (ym3) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(ym3Var.f415332i, (CharSequence) ((ConcurrentHashMap) f232614p).get(aVar))) {
                return ym3Var.f415329f && ym3Var.f415333m != 2;
            }
        }
        return false;
    }

    public static boolean g(i8 i8Var, Map map, String str, String str2, a aVar) {
        String str3;
        String str4;
        String str5;
        boolean z16;
        if (m2.g() <= 1) {
            Objects.toString(i8Var);
            Objects.toString(map);
            Objects.toString(aVar);
            boolean z17 = x8.f182599a;
            c4.b(true);
        }
        long msgId = i8Var.getMsgId();
        if (aVar != null) {
            ((ConcurrentHashMap) f232613o).put(Long.valueOf(msgId), aVar);
        }
        if (x8.D0(str2, "tmpl_type_profilewithrevoke")) {
            str3 = (String) map.get(str + ".fileid");
            if (str3 == null) {
                str3 = "";
            }
            str4 = (String) map.get(str + ".aeskey");
            if (str4 == null) {
                str4 = "";
            }
            str5 = (String) map.get(str + ".filelength");
            if (str5 == null) {
                str5 = "";
            }
            z16 = false;
        } else {
            str3 = (String) map.get(str + ".newformatfileid");
            if (str3 == null) {
                str3 = "";
            }
            str4 = (String) map.get(str + ".newformataeskey");
            if (str4 == null) {
                str4 = "";
            }
            str5 = (String) map.get(str + ".newfromatfilelength");
            if (str5 == null) {
                str5 = "";
            }
            z16 = true;
        }
        if (x8.K0(str3)) {
            str3 = (String) map.get(str + ".fileid");
            if (str3 == null) {
                str3 = "";
            }
            String str6 = (String) map.get(str + ".aeskey");
            str4 = str6 == null ? "" : str6;
            String str7 = (String) map.get(str + ".filelength");
            str5 = str7 == null ? "" : str7;
            z16 = false;
        }
        String str8 = (String) map.get(str + ".historyid");
        if (str8 == null) {
            str8 = "";
        }
        r.Fa();
        if (!w6.k("wcf://selectrecord/downloadcache/")) {
            w6.v("wcf://selectrecord/downloadcache/");
        }
        String str9 = "wcf://selectrecord/downloadcache/" + msgId;
        if (w6.k(str9)) {
            w6.h(str9);
        }
        String strG = k.g(("" + SystemClock.elapsedRealtime() + ", " + msgId).getBytes());
        dm.l lVar = new dm.l();
        lVar.f214949f = f232615q;
        lVar.f214948e = false;
        lVar.field_mediaId = strG;
        lVar.field_fullpath = str9;
        lVar.field_totalLen = Long.parseLong(str5);
        lVar.field_fileType = 5;
        lVar.field_fileId = str3;
        lVar.field_aesKey = str4;
        lVar.field_priority = 2;
        lVar.field_needStorage = false;
        lVar.field_isStreamMedia = false;
        ym3 ym3Var = new ym3();
        ym3Var.f415327d = msgId;
        ym3Var.f415328e = str9;
        ym3Var.f415329f = z16;
        ym3Var.f415330g = i8Var.getCreateTime();
        ym3Var.f415331h = i8Var.V0();
        ym3Var.f415332i = str8;
        ((ConcurrentHashMap) f232612n).put(strG, ym3Var);
        ((ConcurrentHashMap) f232614p).put(new g73.a(i8Var.getMsgId(), i8Var.V0()), str8);
        boolean zAa = ((wv.l) ((z) n0.c(z.class))).aa(lVar);
        m2.j("MicroMsg.selectRecord.SysMsgTemplateLinkHandlerHistory", "add download cdn task : %b, msgId : %s, newWay:%s", Boolean.valueOf(zAa), Long.valueOf(msgId), Boolean.valueOf(z16));
        if (!zAa) {
            m2.j("MicroMsg.selectRecord.SysMsgTemplateLinkHandlerHistory", "triggerErrorCallback errCode:%s errMsg:%s", 0, "add to cdn failed");
        }
        return z16;
    }

    @Override // a63.n
    public String a() {
        return "link_history";
    }

    @Override // a63.n
    public CharSequence b(Map map, String str, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) {
        i8 i8VarCh;
        if (map == null) {
            return null;
        }
        String string = bundle != null ? bundle.getString("conv_talker_username") : "";
        String str2 = (String) map.get(str + ".title");
        boolean z16 = x8.f182599a;
        String str3 = str2 == null ? "" : str2;
        String string2 = bundle.getString("template_type");
        m2.g();
        if (x8.D0(string2, "tmpl_type_profile") && (i8VarCh = g0.ch(string, bundle.getLong("msg_id"))) != null) {
            if (((i8VarCh.F & 262144) != 0) || f(i8VarCh)) {
                String str4 = (String) map.get(str + ".newformattitle");
                String str5 = str4 != null ? str4 : "";
                return !TextUtils.isEmpty(str5) ? str5 : str3;
            }
        }
        SpannableString spannableString = new SpannableString(str3);
        spannableString.setSpan(new d(this, 1, null, map, bundle, string, weakReference, str, weakReference2), 0, str3.length(), 33);
        return spannableString;
    }

    @Override // a63.n
    public void c() {
        super.c();
    }
}
