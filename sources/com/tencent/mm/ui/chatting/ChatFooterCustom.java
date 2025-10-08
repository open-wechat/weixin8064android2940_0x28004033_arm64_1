package com.tencent.mm.ui.chatting;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.PublishLocationEvent;
import com.tencent.mm.autogen.events.PublishScanCodeResultEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.gk;
import dl.yo;
import dl.zo;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes7.dex */
public class ChatFooterCustom extends LinearLayout implements View.OnClickListener, nt0.bc {
    public static final /* synthetic */ int F = 0;
    public final HashSet A;
    public bu0.g0 B;
    public String C;
    public int D;
    public final Object E;

    /* renamed from: d */
    public LinearLayout f186540d;

    /* renamed from: e */
    public ImageView f186541e;

    /* renamed from: f */
    public ImageView f186542f;

    /* renamed from: g */
    public LinearLayout f186543g;

    /* renamed from: h */
    public l2 f186544h;

    /* renamed from: i */
    public com.tencent.mm.pluginsdk.ui.chat.p4 f186545i;

    /* renamed from: m */
    public com.tencent.mm.ui.chatting.component.biz.f0 f186546m;

    /* renamed from: n */
    public Boolean f186547n;

    /* renamed from: o */
    public final Map f186548o;

    /* renamed from: p */
    public final List f186549p;

    /* renamed from: q */
    public int f186550q;

    /* renamed from: r */
    public String f186551r;

    /* renamed from: s */
    public com.tencent.mm.storage.d3 f186552s;

    /* renamed from: t */
    public vj.o f186553t;

    /* renamed from: u */
    public GetLocationListener f186554u;

    /* renamed from: v */
    public GetScanCodeListener f186555v;

    /* renamed from: w */
    public MMFragment f186556w;

    /* renamed from: x */
    public boolean f186557x;

    /* renamed from: y */
    public boolean f186558y;

    /* renamed from: z */
    public final List f186559z;

    public class GetLocationListener extends IListener<PublishLocationEvent> {
        public GetLocationListener() {
            super(com.tencent.mm.app.b0.f50648d);
            this.__eventId = 82634054;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) throws Throwable {
            PublishLocationEvent publishLocationEvent = (PublishLocationEvent) iEvent;
            int i16 = publishLocationEvent.f51977g.f214667a;
            ChatFooterCustom chatFooterCustom = ChatFooterCustom.this;
            if (i16 == 0) {
                chatFooterCustom.f(1005, publishLocationEvent);
                return false;
            }
            if (i16 != 1) {
                return false;
            }
            chatFooterCustom.f(1006, publishLocationEvent);
            return false;
        }
    }

    public class GetScanCodeListener extends IListener<PublishScanCodeResultEvent> {
        public GetScanCodeListener() {
            super(com.tencent.mm.app.b0.f50648d);
            this.__eventId = 1233251508;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) throws Throwable {
            PublishScanCodeResultEvent publishScanCodeResultEvent = (PublishScanCodeResultEvent) iEvent;
            int i16 = publishScanCodeResultEvent.f51978g.f214772a;
            ChatFooterCustom chatFooterCustom = ChatFooterCustom.this;
            if (i16 == 0) {
                chatFooterCustom.f(1003, publishScanCodeResultEvent);
                return false;
            }
            if (i16 != 1) {
                return false;
            }
            chatFooterCustom.f(1004, publishScanCodeResultEvent);
            return false;
        }
    }

    public ChatFooterCustom(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private String getSender() {
        com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "getSender true " + nt0.w1.s(), null);
        return nt0.w1.s();
    }

    @Override // nt0.bc
    public void D0(com.tencent.mm.modelbase.p0 p0Var) throws XmlPullParserException, IOException {
        String strG = yy0.j1.g(p0Var.f66635a.f395287h);
        com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "SysCmdMsgExtension:" + strG, null);
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
            XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
            xmlPullParserNewPullParser.setInput(new StringReader(strG));
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                if (eventType == 0 || eventType == 2) {
                    String name = xmlPullParserNewPullParser.getName();
                    if ("sysmsg".equals(name)) {
                        if ("type".equals(xmlPullParserNewPullParser.getAttributeName(0))) {
                            xmlPullParserNewPullParser.getAttributeValue(0);
                        }
                    } else if (gl.d4.COL_USERNAME.equals(name)) {
                        xmlPullParserNewPullParser.nextText();
                    } else if ("data".equals(name)) {
                        xmlPullParserNewPullParser.nextText();
                    }
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("ChatCustomFooter", e16, "", new Object[0]);
        }
    }

    @Override // nt0.bc
    public void U0(com.tencent.mm.modelbase.r0 r0Var) {
    }

    public void a(bu0.g0 g0Var) {
        String str = "" + g0Var.f17827a + g0Var.f17830d;
        synchronized (this.E) {
            ((LinkedList) this.f186559z).add(str);
        }
        com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "addToMenuClickCmdList %s %d", str, Integer.valueOf(((LinkedList) this.f186559z).size()));
    }

    public void b() {
        com.tencent.mm.storage.d3 d3Var = this.f186552s;
        if (d3Var != null && d3Var.f248408q1 == 1) {
            com.tencent.mm.storage.o7 o7VarS = nt0.n8.b().s();
            String strH1 = this.f186552s.h1();
            com.tencent.mm.storage.q3 q3Var = (com.tencent.mm.storage.q3) o7VarS;
            q3Var.getClass();
            if (strH1 == null || strH1.length() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationStorage", "setMoveUp conversation failed", null);
            } else {
                q3Var.T(q3Var.p(strH1));
            }
        }
    }

    public final void c(bu0.g0 g0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", g0Var.b(), null);
        nt0.n8.e().g(new bu0.n2(this.f186551r, 1, g0Var.b(), null, getContext() instanceof Activity ? ((Activity) getContext()).getIntent().getStringExtra("uinserve_search_click_id") : ""));
    }

    public final boolean d(Object obj) throws JSONException {
        if (!(obj instanceof PublishLocationEvent)) {
            com.tencent.mm.sdk.platformtools.m2.e("ChatCustomFooter", "send current location data type error!", null);
            return true;
        }
        yo yoVar = ((PublishLocationEvent) obj).f51977g;
        double d16 = yoVar.f214668b;
        double d17 = yoVar.f214669c;
        int i16 = yoVar.f214670d;
        String str = yoVar.f214671e;
        String str2 = yoVar.f214672f;
        com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "lat:%f , lng:%f , scale: %d , label:%s , poiname:%s", Double.valueOf(d16), Double.valueOf(d17), Integer.valueOf(i16), str, str2);
        bu0.g0 g0Var = this.B;
        if (g0Var == null || g0Var.f17835i != 105) {
            com.tencent.mm.sdk.platformtools.m2.e("ChatCustomFooter", "cache lost or location type is not correct", null);
            return true;
        }
        g0Var.f17834h = "menu_action_success";
        g0Var.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("x", String.valueOf(d16));
            jSONObject.put("y", String.valueOf(d17));
            jSONObject.put("scale", i16);
            jSONObject.put("label", str);
            jSONObject.put("poiname", str2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(oa.b.LOCATION, jSONObject);
            g0Var.f17836j = jSONObject2.toString();
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizMenuItem", e16.toString(), null);
        }
        if (p(this.B)) {
            c(this.B);
            k(this.B);
        }
        return true;
    }

    public final boolean e(Object obj) throws JSONException {
        int i16;
        if (obj != null && (obj instanceof PublishScanCodeResultEvent)) {
            zo zoVar = ((PublishScanCodeResultEvent) obj).f51978g;
            String str = zoVar.f214773b;
            String str2 = zoVar.f214774c;
            if (!com.tencent.mm.plugin.scanner.i1.c(str)) {
                str2 = str + "," + str2;
            }
            bu0.g0 g0Var = this.B;
            if (g0Var != null && ((i16 = g0Var.f17835i) == 100 || i16 == 101)) {
                com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "scan type: %s , scan result:%s", str, str2);
                bu0.g0 g0Var2 = this.B;
                g0Var2.f17834h = "menu_action_success";
                String str3 = com.tencent.mm.plugin.scanner.i1.c(str) ? "qrcode" : "barcode";
                g0Var2.getClass();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("scan_type", str3);
                    jSONObject.put("scan_result", str2);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("scan_code", jSONObject);
                    g0Var2.f17836j = jSONObject2.toString();
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizMenuItem", e16.toString(), null);
                }
                if (!p(this.B)) {
                    return true;
                }
                c(this.B);
                k(this.B);
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.e("ChatCustomFooter", "null pointer in cache or type error", null);
        }
        return false;
    }

    public boolean f(int i16, Object obj) throws Throwable {
        int i17;
        int i18;
        if (obj == null) {
            com.tencent.mm.sdk.platformtools.m2.e("ChatCustomFooter", "returned data is null, maybe serve for UI", null);
            return true;
        }
        if (i16 == 201 || i16 == 203) {
            i16 = 1001;
        } else if (i16 == 217) {
            i16 = 1002;
        }
        switch (i16) {
            case 1001:
                com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "return from camera", null);
                if (!(obj instanceof Intent)) {
                    com.tencent.mm.sdk.platformtools.m2.e("ChatCustomFooter", "type error", null);
                    break;
                } else {
                    String stringExtra = ((Intent) obj).getStringExtra("CropImage_OutputPath");
                    if (stringExtra != null) {
                        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(stringExtra));
                        if (!r6Var.m() || !r6Var.x()) {
                            com.tencent.mm.sdk.platformtools.m2.e("ChatCustomFooter", "%s cannot be retrieved as file or is directory!!", stringExtra);
                            break;
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "%s retrieved!", stringExtra);
                            String strQ = com.tencent.mm.vfs.w6.q(r6Var.t());
                            com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "MD5 is %s", strQ);
                            bu0.g0 g0Var = this.B;
                            if (g0Var != null && ((i17 = g0Var.f17835i) == 102 || i17 == 103)) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(strQ);
                                bu0.g0 g0Var2 = this.B;
                                g0Var2.f17834h = "menu_action_success";
                                g0Var2.a(arrayList);
                                if (p(this.B)) {
                                    c(this.B);
                                    k(this.B);
                                    break;
                                }
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.e("ChatCustomFooter", "camera photo cache lost or temp type error! cannot pass info!", null);
                                break;
                            }
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("ChatCustomFooter", "return null path", null);
                        break;
                    }
                }
                break;
            case 1002:
                com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "return from albumn", null);
                if (!(obj instanceof Intent)) {
                    com.tencent.mm.sdk.platformtools.m2.e("ChatCustomFooter", "type error", null);
                    break;
                } else {
                    ArrayList<String> stringArrayListExtra = ((Intent) obj).getStringArrayListExtra("CropImage_OutputPath_List");
                    ArrayList arrayList2 = new ArrayList();
                    if (stringArrayListExtra != null && stringArrayListExtra.size() != 0) {
                        Iterator<String> it = stringArrayListExtra.iterator();
                        while (it.hasNext()) {
                            String next = it.next();
                            com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "retrieving bitmap path %s", next);
                            if (next != null) {
                                com.tencent.mm.vfs.r6 r6Var2 = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(next));
                                if (r6Var2.m() && r6Var2.x()) {
                                    com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "%s retrieved!", next);
                                    String strQ2 = com.tencent.mm.vfs.w6.q(r6Var2.t());
                                    arrayList2.add(strQ2);
                                    com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "MD5 is %s", strQ2);
                                } else {
                                    com.tencent.mm.sdk.platformtools.m2.e("ChatCustomFooter", "%s cannot be retrieved as file or is directory!!", next);
                                }
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.e("ChatCustomFooter", "no file contained!", null);
                            }
                        }
                        bu0.g0 g0Var3 = this.B;
                        if (g0Var3 != null && ((i18 = g0Var3.f17835i) == 104 || i18 == 103 || i18 == 102)) {
                            g0Var3.f17834h = "menu_action_success";
                            g0Var3.a(arrayList2);
                            if (p(this.B)) {
                                c(this.B);
                                k(this.B);
                                break;
                            }
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e("ChatCustomFooter", "albumn photo cache lost or temp type error! cannot pass info!", null);
                            break;
                        }
                    }
                }
                break;
            case 1003:
                com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "send qrcode wait msg", null);
                if (e(obj)) {
                    ((com.tencent.mm.ui.chatting.component.biz.k) this.f186546m).a();
                    break;
                }
                break;
            case 1004:
                com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "send qrcode direct", null);
                e(obj);
                break;
            case 1005:
                com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "send current", null);
                d(obj);
                break;
            case 1006:
                com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "send selected", null);
                d(obj);
                break;
        }
        return true;
    }

    public void g(ViewGroup viewGroup, String str, int i16) {
        this.C = str;
        this.D = i16;
        this.f186540d = (LinearLayout) findViewById(R.id.bll);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.blq);
        this.f186543g = linearLayout;
        linearLayout.setVisibility(0);
        ImageView imageView = (ImageView) findViewById(R.id.blp);
        this.f186542f = imageView;
        imageView.setVisibility(0);
        this.f186542f.setOnClickListener(new d2(this));
        ImageView imageView2 = (ImageView) findViewById(R.id.blk);
        this.f186541e = imageView2;
        imageView2.setOnClickListener(new e2(this));
        l2 l2Var = new l2(getContext(), viewGroup);
        this.f186544h = l2Var;
        l2Var.f189688d = new f2(this);
    }

    public com.tencent.mm.storage.d3 getTalker() {
        return this.f186552s;
    }

    public String getTalkerUserName() {
        com.tencent.mm.storage.d3 d3Var = this.f186552s;
        if (d3Var == null) {
            return null;
        }
        return d3Var.h1();
    }

    public final void h(bu0.g0 g0Var) {
        String str = g0Var.f17831e;
        com.tencent.mm.storage.d3 d3Var = this.f186552s;
        String strH1 = d3Var != null ? d3Var.h1() : "";
        com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "bizMenu jumpToSearch username: %s, suggestData: %s", strH1, str);
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        Intent intentA = mh4.l2.a();
        intentA.putExtra("ftsneedkeyboard", true);
        intentA.putExtra("ftsbizscene", 75);
        intentA.putExtra("ftsType", 2);
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        Map mapB = mh4.l2.b(75, false, 2);
        HashMap map = (HashMap) mapB;
        map.put("userName", strH1);
        if (!yy0.t1.b(str)) {
            map.put("thirdExtParam", str);
        }
        intentA.putExtra("rawUrl", mh4.l2.e(mapB, 0));
        intentA.putExtra("key_load_js_without_delay", true);
        intentA.putExtra("ftsbizusername", strH1);
        intentA.addFlags(67108864);
        oq4.l.z(getContext(), intentA, null);
    }

    public final void i(bu0.g0 g0Var, String str) {
        q(this.f186551r, g0Var.f17827a + "", g0Var.f17830d, "menu_click", 0, 0, 0, g0Var.f17829c, "", str);
    }

    public final void j(bu0.g0 g0Var) {
        q(this.f186551r, g0Var.f17827a + "", g0Var.f17830d, "menu_action_start", 0, 0, 0, g0Var.f17829c, "", g0Var.f17831e);
    }

    public final void k(bu0.g0 g0Var) {
        q(this.f186551r, g0Var.f17827a + "", g0Var.f17830d, "menu_action_success", 0, 0, 0, g0Var.f17829c, "", g0Var.f17831e);
    }

    public void l(MMFragment mMFragment, vj.o oVar, String str) {
        vj.h hVarC;
        List list;
        bu0.g0 g0Var;
        ImageView imageView;
        vj.h hVar;
        int i16;
        bu0.g0 g0Var2;
        int i17;
        int i18;
        List list2;
        Map map;
        List<bu0.g0> list3;
        gf5.x5 x5Var;
        gf5.x5 x5Var2;
        int i19 = 0;
        vj.h hVarC2 = oVar.K0(false).c();
        if (hVarC2 == null || hVarC2.f383079b == null || str == null) {
            throw new IllegalArgumentException(" menuInfo or username is null ! ");
        }
        int i26 = 1;
        this.f186547n = Boolean.valueOf(str.equals("gh_f0a92aa7146c") || str.equals("gh_3dfda90e39d6"));
        this.f186550q = Math.min(hVarC2.f383079b.size(), 6);
        bu0.g0 g0Var3 = null;
        com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "setMenus, count:" + this.f186550q, null);
        int i27 = this.f186550q;
        if (i27 < 1) {
            throw new IllegalArgumentException(" mTabCount is invalid ! ");
        }
        int i28 = 3;
        int i29 = 8;
        if (i27 > 3) {
            this.f186541e.setVisibility(0);
        } else {
            this.f186541e.setVisibility(8);
        }
        this.f186540d.setWeightSum(Math.min(this.f186550q, 3));
        int i36 = 0;
        for (int i37 = 6; i36 < i37; i37 = 6) {
            FrameLayout frameLayout = (FrameLayout) this.f186540d.getChildAt(i36);
            TextView textView = (TextView) frameLayout.findViewById(R.id.bln);
            textView.setTextSize(i26, Math.min(1.125f, is4.a.q(getContext())) * 17.0f);
            if (this.f186547n.booleanValue()) {
                imageView = (ImageView) frameLayout.findViewById(R.id.rf6);
                View viewFindViewById = frameLayout.findViewById(R.id.blm);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i29));
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/chatting/ChatFooterCustom", "setMenus", "(Lcom/tencent/mm/api/BizInfo$ExtInfo$BizMenuInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(i19)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/ChatFooterCustom", "setMenus", "(Lcom/tencent/mm/api/BizInfo$ExtInfo$BizMenuInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                imageView = (ImageView) frameLayout.findViewById(R.id.blm);
                View viewFindViewById2 = frameLayout.findViewById(R.id.rf6);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(i29));
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/ChatFooterCustom", "setMenus", "(Lcom/tencent/mm/api/BizInfo$ExtInfo$BizMenuInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(i19)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/chatting/ChatFooterCustom", "setMenus", "(Lcom/tencent/mm/api/BizInfo$ExtInfo$BizMenuInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            imageView.setVisibility(i29);
            int i38 = this.f186550q;
            if (i36 < i38) {
                bu0.g0 g0Var4 = (bu0.g0) hVarC2.f383079b.get(i36);
                frameLayout.setTag(g0Var4);
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Context context = getContext();
                String str2 = g0Var4.f17829c;
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str2));
                if (g0Var4.f17828b == 0) {
                    int textSize = (((int) textView.getTextSize()) * 2) / i28;
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    layoutParams.height = textSize;
                    layoutParams.width = textSize;
                    imageView.setLayoutParams(layoutParams);
                    imageView.setImageDrawable(gk.e(getContext(), R.raw.biz_menu_regular, getContext().getResources().getColor(R.color.FG_2)));
                    imageView.setVisibility(i19);
                } else if (g0Var4.f17837k != 0 && !this.f186547n.booleanValue()) {
                    int i39 = g0Var4.f17837k;
                    switch (i39) {
                        case 1:
                            i18 = R.raw.biz_link_regular;
                            break;
                        case 2:
                            i18 = R.raw.biz_mini_program_circle_regular;
                            break;
                        case 3:
                            i18 = R.raw.biz_subscriptions_regular;
                            break;
                        case 4:
                            i18 = R.raw.biz_bubble_circle_regular;
                            break;
                        case 5:
                            i18 = R.raw.biz_scan_regular;
                            break;
                        case 6:
                        case 7:
                            i18 = R.raw.ecs_regular;
                            break;
                        case 8:
                        default:
                            i18 = i19;
                            break;
                        case 9:
                            i18 = R.raw.actionbar_particular_icon;
                            break;
                    }
                    if (i18 != 0) {
                        imageView.setImageDrawable(gk.e(getContext(), i18, getContext().getResources().getColor(R.color.FG_2)));
                        imageView.setVisibility(i19);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("ChatCustomFooter", "get empty res id, username: %s, icon show type: %d", str, Integer.valueOf(i39));
                    }
                }
                if (!this.f186558y) {
                    int i46 = g0Var4.f17828b;
                    if (i46 == 5 || !(i46 != 7 || (x5Var2 = g0Var4.f17838l) == null || x5Var2.d() == null)) {
                        ((com.tencent.mm.plugin.appbrand.service.h4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.h4.class)).ng(com.tencent.mm.plugin.appbrand.service.r5.V);
                        this.f186558y = true;
                    } else if (g0Var4.f17828b == 0 && (list3 = g0Var4.f17833g) != null) {
                        for (bu0.g0 g0Var5 : list3) {
                            int i47 = g0Var5.f17828b;
                            if (i47 == 5 || (i47 == 7 && (x5Var = g0Var5.f17838l) != null && x5Var.d() != null)) {
                                ((com.tencent.mm.plugin.appbrand.service.h4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.h4.class)).ng(com.tencent.mm.plugin.appbrand.service.r5.V);
                                this.f186558y = true;
                            }
                        }
                    }
                }
                frameLayout.setOnClickListener(this);
                frameLayout.setVisibility(0);
                if (str.equals("gh_3dfda90e39d6") && !yy0.t1.b(g0Var4.f17830d) && !yy0.t1.b(g0Var4.f17829c)) {
                    HashSet hashSet = this.A;
                    if (!hashSet.contains(g0Var4.f17829c)) {
                        hashSet.add(g0Var4.f17829c);
                        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
                        Pair pairC = jc3.i.ga().c(new nc3.c(g0Var4.f17830d));
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27779, 2, g0Var4.f17829c, Integer.valueOf((pairC.first != com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT || pairC.second == null) ? 0 : 1), 0);
                    }
                }
                if (this.f186547n.booleanValue()) {
                    com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "needShowRedDot\uff1aregister RedDotComponent", null);
                    com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "registerRedDotComponentForMenu key\uff1a%s\uff0cname\uff1a%s", g0Var4.f17830d, g0Var4.f17829c);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f186548o;
                    if (!concurrentHashMap.containsKey(g0Var4.f17830d)) {
                        mc mcVar = new mc(getContext(), g0Var4.f17830d, new h2(this, textView, g0Var4));
                        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
                        jc3.i.ga().k(mcVar);
                        concurrentHashMap.put(g0Var4.f17830d, mcVar);
                        ArrayList arrayList3 = (ArrayList) this.f186549p;
                        arrayList3.add(mcVar);
                        concurrentHashMap.size();
                        arrayList3.size();
                    }
                    l2 l2Var = this.f186544h;
                    l2Var.getClass();
                    g0Var4.f17833g.size();
                    l2Var.f189689e = Boolean.TRUE;
                    int i48 = 0;
                    while (true) {
                        int size = g0Var4.f17833g.size();
                        list2 = l2Var.f189693i;
                        map = l2Var.f189692h;
                        if (i48 < size) {
                            bu0.g0 g0Var6 = (bu0.g0) g0Var4.f17833g.get(i48);
                            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) map;
                            if (!concurrentHashMap2.containsKey(g0Var6.f17830d)) {
                                mc mcVar2 = new mc(l2Var.f189694m, g0Var6.f17830d, new i2(l2Var));
                                ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
                                jc3.i.ga().k(mcVar2);
                                concurrentHashMap2.put(g0Var6.f17830d, mcVar2);
                                ((ArrayList) list2).add(mcVar2);
                                i48++;
                                hVarC2 = hVarC2;
                                g0Var4 = g0Var4;
                            }
                        }
                    }
                    hVar = hVarC2;
                    ((ConcurrentHashMap) map).size();
                    ((ArrayList) list2).size();
                } else {
                    hVar = hVarC2;
                }
                i16 = 3;
                g0Var2 = null;
                i17 = 8;
            } else {
                hVar = hVarC2;
                i16 = i28;
                if (i36 < i16 || i38 <= i16) {
                    g0Var2 = null;
                    i17 = 8;
                    frameLayout.setVisibility(8);
                } else {
                    g0Var2 = null;
                    frameLayout.setTag(null);
                    textView.setText("");
                    i17 = 8;
                    imageView.setVisibility(8);
                    frameLayout.setOnClickListener(null);
                    frameLayout.setVisibility(0);
                }
            }
            i36++;
            i28 = i16;
            g0Var3 = g0Var2;
            i29 = i17;
            hVarC2 = hVar;
            i19 = 0;
            i26 = 1;
        }
        bu0.g0 g0Var7 = g0Var3;
        this.f186556w = mMFragment;
        this.f186551r = str;
        this.f186553t = oVar;
        GetLocationListener getLocationListener = this.f186554u;
        if (getLocationListener != null) {
            getLocationListener.dead();
        }
        GetScanCodeListener getScanCodeListener = this.f186555v;
        if (getScanCodeListener != null) {
            getScanCodeListener.dead();
        }
        this.f186554u = new GetLocationListener();
        this.f186555v = new GetScanCodeListener();
        this.f186554u.alive();
        this.f186555v.alive();
        if (this.f186557x) {
            return;
        }
        Intent intent = this.f186556w.getIntent();
        int intExtra = intent.getIntExtra("extras_key_parent_index", -1);
        int intExtra2 = intent.getIntExtra("extras_key_sub_index", -1);
        if (intExtra == -1 || (hVarC = this.f186553t.K0(false).c()) == null || (list = hVarC.f383079b) == null) {
            return;
        }
        if (intExtra2 == -1) {
            g0Var = (bu0.g0) list.get(intExtra);
        } else {
            bu0.g0 g0Var8 = (bu0.g0) list.get(intExtra);
            g0Var = g0Var8 != null ? (bu0.g0) g0Var8.f17833g.get(intExtra2) : g0Var7;
        }
        if (g0Var != null) {
            this.f186557x = true;
            b();
            c(g0Var);
            com.tencent.mm.ui.chatting.component.biz.f0 f0Var = this.f186546m;
            if (f0Var != null) {
                ((com.tencent.mm.ui.chatting.component.biz.k) f0Var).a();
            }
        }
    }

    public final void m() {
        if (this.f186556w == null || this.f186552s == null || yy0.t1.b(this.f186551r)) {
            return;
        }
        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
        MMFragment mMFragment = this.f186556w;
        String str = this.f186551r;
        String strH1 = this.f186552s.h1();
        ((i70.e) oVar).getClass();
        com.tencent.mm.pluginsdk.ui.tools.g7.f(mMFragment, 217, 9, 9, 3, str, strH1, null);
    }

    public final void n() {
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(vj0.b.m());
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = com.tencent.mm.vfs.e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, z2VarO);
            if (!(z2VarO2.a() ? z2VarO2.f199952a.t(z2VarO2.f199953b) : false)) {
                Toast.makeText((Activity) getContext(), getContext().getString(R.string.b69), 1).show();
                return;
            }
        }
        if (this.f186556w != null) {
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            if (((i70.e) oVar).da(this.f186556w, vj0.b.m(), "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG, 201)) {
                return;
            }
            Toast.makeText((Activity) getContext(), getContext().getString(R.string.igw), 1).show();
        }
    }

    public final void o() {
        com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", " releaseRedDotResource()", null);
        l2 l2Var = this.f186544h;
        if (l2Var != null) {
            l2Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooterCustomSubmenu", "releaseRedDotResource()", null);
            l2Var.f189690f = "";
            l2Var.f189691g = false;
            Map map = l2Var.f189692h;
            if (map != null) {
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
                if (concurrentHashMap.size() > 0) {
                    concurrentHashMap.clear();
                }
            }
            List list = l2Var.f189693i;
            if (list != null) {
                ArrayList arrayList = (ArrayList) list;
                if (arrayList.size() > 0) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        mc mcVar = (mc) it.next();
                        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
                        jc3.i.ga().r(mcVar);
                    }
                    arrayList.clear();
                }
            }
        }
        Map map2 = this.f186548o;
        if (map2 != null && ((ConcurrentHashMap) map2).size() > 0) {
            ((ConcurrentHashMap) map2).clear();
        }
        List list2 = this.f186549p;
        if (list2 == null || ((ArrayList) list2).size() <= 0) {
            return;
        }
        Iterator it5 = ((ArrayList) list2).iterator();
        while (it5.hasNext()) {
            mc mcVar2 = (mc) it5.next();
            ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
            jc3.i.ga().r(mcVar2);
        }
        ((ArrayList) list2).clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:264:0x053c A[Catch: all -> 0x058d, TryCatch #1 {, blocks: (B:143:0x0005, B:145:0x0029, B:149:0x0038, B:151:0x004a, B:153:0x0054, B:155:0x005c, B:157:0x0064, B:159:0x0085, B:163:0x008c, B:167:0x00bc, B:171:0x0106, B:173:0x010e, B:174:0x0116, B:175:0x0120, B:262:0x0534, B:264:0x053c, B:267:0x0542, B:268:0x0580, B:177:0x0125, B:179:0x0146, B:180:0x0148, B:182:0x014e, B:183:0x0157, B:184:0x017a, B:186:0x0185, B:188:0x0192, B:190:0x019e, B:191:0x01a7, B:193:0x01b7, B:195:0x01bf, B:197:0x01d2, B:201:0x01ff, B:200:0x01fd, B:202:0x0208, B:203:0x0222, B:204:0x022b, B:205:0x024b, B:208:0x0269, B:210:0x027f, B:215:0x0296, B:219:0x02b9, B:223:0x02ea, B:222:0x02e7, B:218:0x02b7, B:225:0x02f4, B:226:0x02ff, B:227:0x031c, B:229:0x0321, B:230:0x033f, B:231:0x035d, B:232:0x0362, B:233:0x0367, B:234:0x036c, B:235:0x0371, B:237:0x0399, B:239:0x03a3, B:241:0x03ad, B:242:0x03ba, B:244:0x03dd, B:246:0x03e7, B:248:0x03f1, B:249:0x03fe, B:251:0x0417, B:252:0x0421, B:253:0x042f, B:255:0x045f, B:257:0x046f, B:258:0x04cc, B:260:0x04f8, B:261:0x04fc, B:168:0x00ce, B:170:0x00d6), top: B:277:0x0005, inners: #0 }] */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void onClick(android.view.View r23) {
        /*
            Method dump skipped, instructions count: 1470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.ChatFooterCustom.onClick(android.view.View):void");
    }

    public boolean p(bu0.g0 g0Var) {
        if (g0Var == null) {
            return false;
        }
        String str = "" + g0Var.f17827a + g0Var.f17830d;
        synchronized (this.E) {
            int i16 = 0;
            while (true) {
                if (i16 >= ((LinkedList) this.f186559z).size()) {
                    i16 = -1;
                    break;
                }
                if (((String) ((LinkedList) this.f186559z).get(i16)).equals(str)) {
                    break;
                }
                i16++;
            }
            if (i16 < 0) {
                com.tencent.mm.sdk.platformtools.m2.e("ChatCustomFooter", "removeOneFromMenuClickCmdList fail %s %d", str, Integer.valueOf(((LinkedList) this.f186559z).size()));
                return false;
            }
            ((LinkedList) this.f186559z).remove(i16);
            com.tencent.mm.sdk.platformtools.m2.e("ChatCustomFooter", "removeOneFromMenuClickCmdList success %s %d", str, Integer.valueOf(((LinkedList) this.f186559z).size()));
            return true;
        }
    }

    public void q(String str, String str2, String str3, String str4, int i16, int i17, int i18, String str5, String str6, String str7) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10809, str, str2, str3, str4, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str5, str6, str7);
    }

    public final void r(boolean z16) {
        Intent intent = new Intent();
        intent.putExtra("map_view_type", 0);
        intent.putExtra("map_indoor_support", 1);
        intent.putExtra("map_sender_name", getSender());
        intent.putExtra("map_talker_name", getTalkerUserName());
        if (z16) {
            intent.putExtra("view_type_key", 1);
            intent.putExtra("key_get_location_type", 1);
        } else {
            intent.putExtra("view_type_key", 0);
            intent.putExtra("key_get_location_type", 0);
        }
        oq4.l.j(getContext(), oa.b.LOCATION, ".ui.RedirectUI", intent, null);
    }

    public final void s() {
        if (!nt0.n8.b().F()) {
            tw4.u7.l(getContext());
        } else {
            tw4.e1.g(getContext(), null, new String[]{getContext().getString(R.string.b1h), getContext().getString(R.string.b1g)}, null, new c2(this));
        }
    }

    public void setOnFooterSwitchListener(com.tencent.mm.pluginsdk.ui.chat.p4 p4Var) {
        this.f186545i = p4Var;
    }

    public void setOnProcessClickListener(com.tencent.mm.ui.chatting.component.biz.f0 f0Var) {
        this.f186546m = f0Var;
    }

    public void setTalker(com.tencent.mm.storage.d3 d3Var) {
        this.f186552s = d3Var;
    }

    public ChatFooterCustom(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f186540d = null;
        this.f186541e = null;
        this.f186542f = null;
        this.f186543g = null;
        this.f186544h = null;
        this.f186545i = null;
        this.f186546m = null;
        this.f186547n = Boolean.FALSE;
        this.f186548o = new ConcurrentHashMap();
        this.f186549p = new ArrayList();
        this.f186550q = 0;
        this.f186557x = false;
        this.f186558y = false;
        this.f186559z = new LinkedList();
        this.A = new HashSet();
        this.C = "";
        this.E = new Object();
    }
}
