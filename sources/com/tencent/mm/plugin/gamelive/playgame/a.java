package com.tencent.mm.plugin.gamelive.playgame;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.feature.gamelive.GameLiveCommonService$IPCLiveControlData;
import com.tencent.mm.ipcinvoker.extension.l;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LiveIntPayload;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LivePlayGamePayLoad;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.widget.dialog.e2;
import com.tencent.mm.ui.widget.dialog.v1;
import i51.l$$b;
import j20.q;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qw2.k1;
import rd5.t0;

/* loaded from: classes8.dex */
public class a implements e {

    /* renamed from: a, reason: collision with root package name */
    public v1 f133606a = null;

    /* renamed from: b, reason: collision with root package name */
    public final Context f133607b;

    /* renamed from: c, reason: collision with root package name */
    public JSONObject f133608c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f133609d;

    /* renamed from: e, reason: collision with root package name */
    public String f133610e;

    /* renamed from: f, reason: collision with root package name */
    public String f133611f;

    /* renamed from: g, reason: collision with root package name */
    public String f133612g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f133613h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f133614i;

    /* renamed from: j, reason: collision with root package name */
    public TextView f133615j;

    /* renamed from: k, reason: collision with root package name */
    public JSONArray f133616k;

    /* renamed from: l, reason: collision with root package name */
    public final GameLiveAppbrandEventService$LivePlayGamePayLoad f133617l;

    /* renamed from: m, reason: collision with root package name */
    public int f133618m;

    /* renamed from: n, reason: collision with root package name */
    public final c f133619n;

    /* renamed from: o, reason: collision with root package name */
    public k1 f133620o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f133621p;

    public a(Context context, JSONObject jSONObject, String str, int i16, k1 k1Var) {
        new JSONObject();
        this.f133609d = false;
        this.f133610e = "";
        this.f133611f = "";
        this.f133612g = "";
        this.f133617l = new GameLiveAppbrandEventService$LivePlayGamePayLoad(0, null, null, null, null, null, 0, null, 0, 0);
        this.f133618m = 6;
        this.f133619n = new c(this);
        this.f133621p = false;
        this.f133607b = context;
        this.f133608c = jSONObject;
        this.f133620o = k1Var;
        a(str, i16);
        b();
    }

    public final void a(String str, int i16) {
        if (!this.f133608c.optBoolean("canJoin", false)) {
            this.f133609d = false;
            return;
        }
        this.f133609d = true;
        this.f133610e = this.f133608c.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
        this.f133611f = this.f133608c.optString("subTitle", "");
        this.f133612g = this.f133608c.optString("statusWording", "");
        this.f133616k = this.f133608c.optJSONArray("condition");
        this.f133618m = this.f133608c.optInt("defaultConditionIndex");
        String str2 = this.f133610e;
        GameLiveAppbrandEventService$LivePlayGamePayLoad gameLiveAppbrandEventService$LivePlayGamePayLoad = this.f133617l;
        gameLiveAppbrandEventService$LivePlayGamePayLoad.f133576e = str2;
        gameLiveAppbrandEventService$LivePlayGamePayLoad.f133577f = this.f133611f;
        gameLiveAppbrandEventService$LivePlayGamePayLoad.f133578g = this.f133612g;
        gameLiveAppbrandEventService$LivePlayGamePayLoad.f133579h = this.f133608c.optString("teamupExtraData", "");
        gameLiveAppbrandEventService$LivePlayGamePayLoad.f133580i = str;
        gameLiveAppbrandEventService$LivePlayGamePayLoad.f133581m = i16;
        gameLiveAppbrandEventService$LivePlayGamePayLoad.f133575d = this.f133618m;
        gameLiveAppbrandEventService$LivePlayGamePayLoad.f133582n = this.f133608c.optString(ConstantsKinda.INTENT_LITEAPP_PATH, "");
        gameLiveAppbrandEventService$LivePlayGamePayLoad.f133583o = this.f133608c.optInt("sourceType");
    }

    public void b() {
        GameLiveAppbrandEventService$LivePlayGamePayLoad gameLiveAppbrandEventService$LivePlayGamePayLoad;
        JSONObject jSONObject;
        boolean z16 = this.f133609d;
        Context context = this.f133607b;
        if (!z16) {
            v1 v1Var = new v1(context, 0, false, false);
            this.f133606a = v1Var;
            v1Var.f198628s = new e2() { // from class: com.tencent.mm.plugin.gamelive.playgame.a$$a
                @Override // com.tencent.mm.ui.widget.dialog.e2
                public final void onDismiss() throws JSONException {
                    k1 k1Var = this.f133622a.f133620o;
                    if (k1Var != null) {
                        ((l$$b) k1Var).a(0, 0, true);
                    }
                }
            };
            v1Var.f198624o = true;
            v1Var.j(R.layout.f44136f4);
            ((ViewGroup) this.f133606a.f198618f.findViewById(R.id.gpy)).setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.gamelive.playgame.a$$b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a aVar = this.f133623d;
                    aVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameAnchorInviteWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", aVar, array);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(view);
                    Object[] array2 = arrayList2.toArray();
                    arrayList2.clear();
                    ie0.a.b("com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameAnchorInviteWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", aVar, array2);
                    aVar.f133606a.o();
                    ie0.a.h(aVar, "com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameAnchorInviteWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    ie0.a.h(aVar, "com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameAnchorInviteWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            this.f133606a.q();
            return;
        }
        if (this.f133606a == null) {
            this.f133606a = new v1(context, 0, true, false);
            v1 v1Var2 = new v1(context, 0, false, false);
            this.f133606a = v1Var2;
            v1Var2.f198628s = new e2() { // from class: com.tencent.mm.plugin.gamelive.playgame.a$$c
                @Override // com.tencent.mm.ui.widget.dialog.e2
                public final void onDismiss() throws JSONException {
                    a aVar = this.f133624a;
                    k1 k1Var = aVar.f133620o;
                    if (k1Var == null || aVar.f133621p) {
                        return;
                    }
                    ((l$$b) k1Var).a(0, 0, true);
                    GameLiveAppbrandEventService$LivePlayGamePayLoad gameLiveAppbrandEventService$LivePlayGamePayLoad2 = aVar.f133617l;
                    gameLiveAppbrandEventService$LivePlayGamePayLoad2.f133584p = 3;
                    l.a(z9.f182649a, new GameLiveCommonService$IPCLiveControlData(j20.l.f276157y, null, 0, gameLiveAppbrandEventService$LivePlayGamePayLoad2), q.class, null);
                }
            };
            v1Var2.f198624o = true;
            v1Var2.j(R.layout.f44140f8);
            View view = this.f133606a.f198618f;
            view.findViewById(R.id.gpx).setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.gamelive.playgame.a$$d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    final a aVar = this.f133625d;
                    aVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view2);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameAnchorInviteWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", aVar, array);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(view2);
                    Object[] array2 = arrayList2.toArray();
                    arrayList2.clear();
                    ie0.a.b("com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameAnchorInviteWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", aVar, array2);
                    aVar.f133621p = true;
                    aVar.f133606a.o();
                    l.a(z9.f182649a, new GameLiveCommonService$IPCLiveControlData(j20.l.f276156x, null, 0, aVar.f133617l), q.class, new r() { // from class: com.tencent.mm.plugin.gamelive.playgame.a$$g
                        @Override // com.tencent.mm.ipcinvoker.r
                        public final void a(Object obj) throws JSONException {
                            a aVar2 = aVar;
                            aVar2.getClass();
                            GameLiveAppbrandEventService$LiveIntPayload gameLiveAppbrandEventService$LiveIntPayload = (GameLiveAppbrandEventService$LiveIntPayload) ((GameLiveCommonService$IPCLiveControlData) obj).f63188g;
                            if (aVar2.f133620o != null && aVar2.f133621p) {
                                m2.j("GameLivePlayGameAnchorInviteWidget", "zbqzbq callback", null);
                                ((l$$b) aVar2.f133620o).a(aVar2.f133618m, gameLiveAppbrandEventService$LiveIntPayload.f133569d, false);
                                aVar2.f133621p = false;
                            }
                            ((t0) t0.f344539d).B(new b(aVar2, gameLiveAppbrandEventService$LiveIntPayload));
                        }
                    });
                    ie0.a.h(aVar, "com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameAnchorInviteWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    ie0.a.h(aVar, "com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameAnchorInviteWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            ((ViewGroup) view.findViewById(R.id.gpy)).setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.gamelive.playgame.a$$e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    a aVar = this.f133626d;
                    aVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view2);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameAnchorInviteWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", aVar, array);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(view2);
                    Object[] array2 = arrayList2.toArray();
                    arrayList2.clear();
                    ie0.a.b("com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameAnchorInviteWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", aVar, array2);
                    aVar.f133606a.o();
                    ie0.a.h(aVar, "com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameAnchorInviteWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    ie0.a.h(aVar, "com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameAnchorInviteWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            this.f133613h = (TextView) view.findViewById(R.id.gpz);
            this.f133614i = (TextView) view.findViewById(R.id.f41631gq0);
            this.f133615j = (TextView) view.findViewById(R.id.f41632gq1);
            ((ViewGroup) view.findViewById(R.id.f41633gq2)).setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.gamelive.playgame.a$$f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws JSONException {
                    a aVar = this.f133627d;
                    aVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view2);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameAnchorInviteWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", aVar, array);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(view2);
                    Object[] array2 = arrayList2.toArray();
                    arrayList2.clear();
                    ie0.a.b("com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameAnchorInviteWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", aVar, array2);
                    JSONArray jSONArray = aVar.f133616k;
                    int i16 = aVar.f133618m;
                    c cVar = aVar.f133619n;
                    ArrayList arrayList3 = cVar.f133633g;
                    try {
                        arrayList3.clear();
                        for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i17);
                            arrayList3.add(new f(cVar, jSONObject2.optInt("conditionId"), jSONObject2.optString("wording")));
                        }
                        m2.j("GameLivePlayGameConditionChoosePage", "condition size:%d", Integer.valueOf(arrayList3.size()));
                    } catch (JSONException unused) {
                    }
                    cVar.f133634h = i16;
                    aVar.f133606a.h(cVar);
                    ie0.a.h(aVar, "com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameAnchorInviteWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    ie0.a.h(aVar, "com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameAnchorInviteWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
        }
        this.f133613h.setText(this.f133610e);
        this.f133614i.setText(this.f133611f);
        this.f133615j.setText(this.f133612g);
        TextView textView = (TextView) this.f133606a.f198618f.findViewById(R.id.krq);
        int i16 = 0;
        while (true) {
            int length = this.f133616k.length();
            gameLiveAppbrandEventService$LivePlayGamePayLoad = this.f133617l;
            if (i16 >= length) {
                break;
            }
            try {
                jSONObject = this.f133616k.getJSONObject(i16);
            } catch (Exception e16) {
                boolean z17 = x8.f182599a;
                m2.e("GameLivePlayGameAnchorInviteWidget", c4.c(e16), null);
            }
            if (jSONObject.optInt("conditionId") == this.f133618m) {
                textView.setText(jSONObject.optString("wording"));
                break;
            }
            if (i16 == this.f133616k.length() - 1) {
                int iOptInt = jSONObject.optInt("conditionId");
                this.f133618m = iOptInt;
                gameLiveAppbrandEventService$LivePlayGamePayLoad.f133575d = iOptInt;
                textView.setText(jSONObject.optString("wording"));
            }
            i16++;
        }
        this.f133606a.q();
        gameLiveAppbrandEventService$LivePlayGamePayLoad.f133584p = 1;
        l.a(z9.f182649a, new GameLiveCommonService$IPCLiveControlData(j20.l.f276157y, null, 0, gameLiveAppbrandEventService$LivePlayGamePayLoad), q.class, null);
    }
}
