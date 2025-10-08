package com.tencent.mm.plugin.game.ui.chat_tab;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.GameLifeSessionStruct;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.tb;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class z extends c2 {

    /* renamed from: d */
    public int f132905d;

    /* renamed from: e */
    public final List f132906e = new LinkedList();

    /* renamed from: f */
    public final /* synthetic */ GameHotMsgView f132907f;

    public z(GameHotMsgView gameHotMsgView) {
        this.f132907f = gameHotMsgView;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((LinkedList) this.f132906e).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) throws JSONException {
        y yVar = (y) h3Var;
        a0 a0Var = (a0) ((LinkedList) this.f132906e).get(i16);
        yVar.itemView.setOnClickListener(new x(yVar, a0Var, i16));
        TextView textView = yVar.f132896h;
        textView.setVisibility(8);
        yVar.f132897i.setVisibility(8);
        iw2.i iVar = a0Var.f132794e;
        z zVar = yVar.f132898m;
        if (iVar != null) {
            x05.a.a(yVar.f132894f, iVar.field_talker);
            yVar.f132895g.setText(a0Var.f132794e.G);
            if (a0Var.f132794e.field_unReadCount > 0) {
                textView.setVisibility(0);
                int i17 = a0Var.f132794e.field_unReadCount;
                if (i17 > 99) {
                    textView.setText("");
                    textView.setBackgroundResource(R.raw.badge_count_more);
                } else {
                    textView.setText(String.valueOf(i17));
                    textView.setBackgroundResource(tb.b(zVar.f132907f.Y1, i17));
                }
            }
            Map map = yVar.f132892d;
            String str = a0Var.f132794e.field_sessionId;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            HashMap map2 = (HashMap) map;
            if (!map2.containsKey(str)) {
                String str2 = a0Var.f132794e.field_sessionId;
                map2.put(str2 != null ? str2 : "", Boolean.TRUE);
                hw2.m mVarGa = ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).ga(a0Var.f132794e.field_selfUserName);
                iw2.i iVar2 = a0Var.f132794e;
                hw2.m mVar = iVar2.F;
                if (mVar != null && mVarGa != null) {
                    com.tencent.mm.game.report.d dVar = com.tencent.mm.game.report.e.f64196a;
                    int i18 = i16 + 1;
                    int i19 = zVar.f132905d;
                    String str3 = iVar2.field_sessionId;
                    long j16 = mVarGa.field_accountType;
                    String str4 = iVar2.field_selfUserName;
                    long j17 = mVar.field_accountType;
                    String str5 = iVar2.field_talker;
                    long jY0 = iVar2.y0();
                    GameHotMsgView gameHotMsgView = zVar.f132907f;
                    long j18 = gameHotMsgView.Z1;
                    if (j18 <= 0) {
                        j18 = gameHotMsgView.f132686a2;
                    }
                    dVar.f(i18, 1L, i19, str3, j16, str4, j17, str5, jY0, (int) j18, null, Integer.valueOf(a0Var.f132794e.field_unReadCount));
                }
            }
        }
        if (yVar.f132893e) {
            yVar.f132893e = false;
            int i26 = zVar.f132905d;
            GameHotMsgView gameHotMsgView2 = zVar.f132907f;
            long j19 = gameHotMsgView2.Z1;
            if (j19 <= 0) {
                j19 = gameHotMsgView2.f132686a2;
            }
            GameLifeSessionStruct gameLifeSessionStruct = new GameLifeSessionStruct();
            gameLifeSessionStruct.f55504d = 2L;
            gameLifeSessionStruct.f55505e = 202L;
            gameLifeSessionStruct.f55506f = 0L;
            gameLifeSessionStruct.f55507g = 1L;
            gameLifeSessionStruct.f55508h = (int) j19;
            gameLifeSessionStruct.f55515o = i26;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("list_state", i26 == 0 ? 2 : 1);
            gameLifeSessionStruct.p(URLEncoder.encode(jSONObject.toString()));
            gameLifeSessionStruct.k();
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new y(this, LayoutInflater.from(this.f132907f.Y1).inflate(R.layout.bgc, (ViewGroup) null));
    }
}
