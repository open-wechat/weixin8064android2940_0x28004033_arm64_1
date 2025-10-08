package fp3;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ShareRoomHistoryCheckStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import java.lang.ref.WeakReference;
import java.util.Map;
import o53.r;
import p53.j1;
import sn0.g0;
import tw4.e1;
import xp4.l3;

/* loaded from: classes7.dex */
public class d extends p53.a {

    /* renamed from: e */
    public final /* synthetic */ Map f232605e;

    /* renamed from: f */
    public final /* synthetic */ Bundle f232606f;

    /* renamed from: g */
    public final /* synthetic */ String f232607g;

    /* renamed from: h */
    public final /* synthetic */ WeakReference f232608h;

    /* renamed from: i */
    public final /* synthetic */ WeakReference f232609i;

    /* renamed from: m */
    public final /* synthetic */ f f232610m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, int i16, l3 l3Var, Map map, Bundle bundle, String str, WeakReference weakReference, String str2, WeakReference weakReference2) {
        super(i16, l3Var);
        this.f232610m = fVar;
        this.f232605e = map;
        this.f232606f = bundle;
        this.f232607g = str;
        this.f232608h = weakReference;
        this.f232609i = weakReference2;
    }

    @Override // p53.a
    public void a(View view) throws NumberFormatException {
        String str;
        Map map;
        f fVar = this.f232610m;
        fVar.getClass();
        int i16 = 0;
        while (true) {
            str = ".sysmsg.sysmsgtemplate.content_template.link_list.link";
            if (i16 != 0) {
                str = ".sysmsg.sysmsgtemplate.content_template.link_list.link" + i16;
            }
            map = this.f232605e;
            if (x8.K0((String) map.get(str))) {
                str = null;
                break;
            }
            if (x8.D0((String) map.get(str + ".$type"), "link_history")) {
                break;
            } else {
                i16++;
            }
        }
        Bundle bundle = this.f232606f;
        i8 i8VarCh = g0.ch(this.f232607g, bundle.getLong("msg_id"));
        boolean z16 = (i8VarCh.F & 4096) > 0;
        WeakReference weakReference = this.f232608h;
        if (z16) {
            e1.x((Context) weakReference.get(), a3.f181960a.getString(R.string.htv), "", a3.f181960a.getString(R.string.l_e), new c(this));
        } else if (weakReference != null) {
            try {
                if (weakReference.get() != null) {
                    fVar.f232617f = bundle.getLong("msg_sever_id");
                    fVar.f232618g = bundle.getString("conv_talker_username");
                    fVar.f232619h = bundle.getString("send_msg_username");
                    long msgId = i8VarCh.getMsgId();
                    StringBuilder sb6 = new StringBuilder("wcf://selectrecord/");
                    r.Fa();
                    sb6.append(msgId);
                    String string = sb6.toString();
                    fVar.f232620i = string;
                    if (w6.k(string)) {
                        f.e(i8VarCh.getMsgId(), fVar.f232617f, fVar.f232619h, fVar.f232618g, new String(w6.O(fVar.f232620i, 0, -1)));
                    } else {
                        fVar.f232621m = true;
                        Context context = (Context) weakReference.get();
                        ProgressDialog progressDialog = fVar.f232616e;
                        if (progressDialog == null) {
                            fVar.f232616e = e1.P(context, context.getString(R.string.yv), context.getString(R.string.vx), true, true, new e(fVar));
                        } else if (!progressDialog.isShowing()) {
                            fVar.f232616e.show();
                        }
                        f.g(i8VarCh, map, str, "tmpl_type_profilewithrevoke", fVar);
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.selectRecord.SysMsgTemplateLinkHandlerHistory", "Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
            }
        }
        String string2 = bundle.getString("conv_talker_username", null);
        int i17 = x8.D0(bundle.getString("template_type"), "tmpl_type_profilewithrevoke") ^ true ? 2 : 1;
        long j16 = Long.parseLong(i8VarCh.b2());
        ShareRoomHistoryCheckStruct shareRoomHistoryCheckStruct = new ShareRoomHistoryCheckStruct();
        shareRoomHistoryCheckStruct.f57428d = shareRoomHistoryCheckStruct.b("RoomId", string2, true);
        shareRoomHistoryCheckStruct.f57429e = i17;
        shareRoomHistoryCheckStruct.f57430f = j16;
        shareRoomHistoryCheckStruct.n();
        shareRoomHistoryCheckStruct.k();
        ((a63.e) ((j1) n0.c(j1.class))).ga("link_history", this.f232605e, this.f232606f, this.f232608h, this.f232609i);
    }
}
