package um;

import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Pair;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.chatroom.ui.uic.SelectWxChatRoomAddMemberUIC$recordMsgNetSceneEventIListener$2$1;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.chatting.t3;
import hl.i1;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import nt0.kc;

/* loaded from: classes7.dex */
public final class w0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f374226d;

    /* renamed from: e, reason: collision with root package name */
    public int f374227e;

    /* renamed from: f, reason: collision with root package name */
    public int f374228f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f374229g;

    /* renamed from: h, reason: collision with root package name */
    public long f374230h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f374231i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f374232m;

    /* renamed from: n, reason: collision with root package name */
    public Pair f374233n;

    /* renamed from: o, reason: collision with root package name */
    public dm.g f374234o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f374235p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f374236q;

    /* renamed from: r, reason: collision with root package name */
    public List f374237r;

    /* renamed from: s, reason: collision with root package name */
    public dm.g f374238s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f374239t;

    /* renamed from: u, reason: collision with root package name */
    public final HashMap f374240u;

    /* renamed from: v, reason: collision with root package name */
    public final HashMap f374241v;

    /* renamed from: w, reason: collision with root package name */
    public final dm.j f374242w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f374226d = oh5.h.a(new u0(this));
        this.f374230h = -1L;
        this.f374233n = new Pair(new g73.a(-1L, ""), Boolean.FALSE);
        this.f374237r = new ArrayList();
        this.f374239t = oh5.h.a(new r0(activity, this));
        this.f374240u = new HashMap();
        this.f374241v = new HashMap();
        this.f374242w = new q0(this);
    }

    public final String I3() {
        String stringExtra = getIntent().getStringExtra("chatroomName");
        return stringExtra == null ? "" : stringExtra;
    }

    public final dm.l J3(String str, boolean z16) throws NoSuchAlgorithmException {
        dm.l lVar = new dm.l();
        lVar.f214948e = true;
        lVar.f214949f = this.f374242w;
        StringBuilder sb6 = new StringBuilder("");
        boolean z17 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime());
        sb6.append(", ");
        sb6.append(str);
        byte[] bytes = sb6.toString().getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String field_mediaId = rj.k.g(bytes);
        lVar.field_mediaId = field_mediaId;
        lVar.field_fullpath = str;
        lVar.field_thumbpath = "";
        lVar.field_fileType = 5;
        lVar.field_talker = "";
        lVar.field_priority = 2;
        lVar.field_needStorage = false;
        lVar.field_isStreamMedia = false;
        lVar.field_appType = 0;
        lVar.field_bzScene = 0;
        HashMap map = this.f374240u;
        kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
        String field_fullpath = lVar.field_fullpath;
        kotlin.jvm.internal.o.f(field_fullpath, "field_fullpath");
        map.put(field_mediaId, field_fullpath);
        HashMap map2 = this.f374241v;
        String field_mediaId2 = lVar.field_mediaId;
        kotlin.jvm.internal.o.f(field_mediaId2, "field_mediaId");
        String field_mediaId3 = lVar.field_mediaId;
        kotlin.jvm.internal.o.f(field_mediaId3, "field_mediaId");
        String field_fullpath2 = lVar.field_fullpath;
        kotlin.jvm.internal.o.f(field_fullpath2, "field_fullpath");
        map2.put(field_mediaId2, new j0(field_mediaId3, field_fullpath2, z16));
        return lVar;
    }

    public final i1 K3() {
        return (i1) ((oh5.n) this.f374226d).getValue();
    }

    public final void L3(int i16, String str, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(i16);
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        objArr[1] = str;
        m2.j("MicroMsg.SelectWxChatRoomAddMemberUIC", "triggerErrorCallback errCode:%s errMsg:%s", objArr);
        this.f374232m = true;
        this.f374236q = true;
        this.f374231i = false;
        this.f374235p = false;
        M3();
        ((rd5.t0) rd5.t0.f344539d).B(new t0(this, str2));
        cp3.a aVarA = cp3.a.a();
        long jA = kc.a();
        long j16 = aVarA.f205214f;
        if (jA > j16) {
            aVarA.f205209a.f57454s = jA - j16;
        }
        cp3.a.a().f205217i++;
    }

    public final void M3() {
        zs4.b.g(new v0(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N3() {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: um.w0.N3():void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) throws UnsupportedEncodingException {
        super.onActivityResult(i16, i17, intent);
        if (intent == null || i16 != 10001) {
            return;
        }
        boolean z16 = false;
        int intExtra = intent.getIntExtra("select_record_msg_num", 0);
        this.f374227e = intExtra;
        this.f374228f = intExtra;
        this.f374229g = intent.getStringArrayListExtra("key_selected_record_msg_list");
        this.f374234o = null;
        this.f374238s = null;
        this.f374232m = false;
        this.f374236q = false;
        if (this.f374227e == 0) {
            this.f374231i = false;
            this.f374235p = false;
            M3();
        } else {
            this.f374231i = true;
            this.f374235p = true;
            this.f374230h = intent.getLongExtra("select_record_min_msg_id", -1L);
            d90.v0 v0Var = (d90.v0) bv4.n0.c(d90.v0.class);
            int i18 = this.f374227e;
            ((a15.e) v0Var).getClass();
            int iG = t3.g();
            if (1 <= iG && iG < i18) {
                z16 = true;
            }
            if (z16) {
                this.f374228f = t3.g();
            }
            M3();
            cp3.a.a().f205214f = kc.a();
            this.f374237r = new ArrayList(t3.f190173a.f190124a);
            Pair pairI = t3.i(getActivity(), "msginfo@fakeuser", true, I3());
            this.f374233n = pairI;
            if (((Boolean) pairI.second).booleanValue()) {
                N3();
            } else {
                ((SelectWxChatRoomAddMemberUIC$recordMsgNetSceneEventIListener$2$1) ((oh5.n) this.f374239t).getValue()).alive();
            }
        }
        cp3.a.a().f205209a.f57444i = this.f374228f;
        m2.j("MicroMsg.SelectWxChatRoomAddMemberUIC", "GET_SELECT_RECORD_MSG selectMsgNum:%s actualSelectMsgNum:%s msgId:%s direct:%s", Integer.valueOf(this.f374227e), Integer.valueOf(this.f374228f), Long.valueOf(((g73.a) this.f374233n.first).f236580a), this.f374233n.second);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        ft4.f stateCenter2;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null && (stateCenter2 = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter2.l3(getActivity(), new k0(this));
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 == null || (stateCenter = baseMvvmActivityC32.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new p0(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        if (((d90.v0) bv4.n0.c(d90.v0.class)) != null) {
            t3.a();
        }
    }
}
