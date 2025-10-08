package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.feature.sight.api.ISightJNIService;
import com.tencent.mm.opensdk.modelmsg.WXFileObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;
import wq4.pw0;
import wq4.q04;
import wq4.v72;
import wq4.y51;

/* loaded from: classes12.dex */
public final class j9 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ Context f126743d;

    /* renamed from: e */
    public final /* synthetic */ JSONObject f126744e;

    /* renamed from: f */
    public final /* synthetic */ BaseFinderFeed f126745f;

    /* renamed from: g */
    public final /* synthetic */ q04 f126746g;

    /* renamed from: h */
    public final /* synthetic */ n9 f126747h;

    /* renamed from: i */
    public final /* synthetic */ c75.s0 f126748i;

    /* renamed from: m */
    public final /* synthetic */ String f126749m;

    /* renamed from: n */
    public final /* synthetic */ long f126750n;

    public j9(Context context, JSONObject jSONObject, BaseFinderFeed baseFinderFeed, q04 q04Var, n9 n9Var, c75.s0 s0Var, String str, long j16) {
        this.f126743d = context;
        this.f126744e = jSONObject;
        this.f126745f = baseFinderFeed;
        this.f126746g = q04Var;
        this.f126747h = n9Var;
        this.f126748i = s0Var;
        this.f126749m = str;
        this.f126750n = j16;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        com.tencent.mm.vfs.x1 x1VarM;
        int itemId = menuItem.getItemId();
        q04 q04Var = this.f126746g;
        Context context = this.f126743d;
        n9 n9Var = this.f126747h;
        c75.s0 holder = this.f126748i;
        BaseFinderFeed feed = this.f126745f;
        jl2.j jVar = jl2.j.f280882a;
        switch (itemId) {
            case 1:
                Context context2 = this.f126743d;
                String string = this.f126744e.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                jl2.j.b(jVar, context2, string, null, 4, null);
                break;
            case 2:
                String str = this.f126749m;
                com.tencent.mm.sdk.platformtools.b0.e(str);
                co.a.makeText(holder.f20431e, "debug info " + str, 1).show();
                break;
            case 3:
                Context context3 = this.f126743d;
                StringBuilder sb6 = new StringBuilder("\u540e\u53f0\u914d\u7f6e:\n");
                pw0 enhanceTriggerConfig = feed.getFeedObject().getEnhanceTriggerConfig();
                sb6.append(enhanceTriggerConfig != null ? enhanceTriggerConfig.toJSON() : null);
                jl2.j.b(jVar, context3, sb6.toString(), null, 4, null);
                break;
            case 4:
                if (q04Var != null) {
                    Context context4 = this.f126743d;
                    oe2.p4 p4VarC = ej2.h.f221756a.c(this.f126750n, q04Var, false);
                    jl2.j.b(jVar, context4, "path:" + p4VarC.getPath() + " \nsize:" + com.tencent.mm.sdk.platformtools.x8.e0(com.tencent.mm.vfs.w6.l(p4VarC.getPath())) + "\nmediaId:" + p4VarC.f319079e.getString(9) + "\nurl=" + q04Var.getString(0) + " \n" + ((ISightJNIService) bv4.n0.c(ISightJNIService.class)).getSimpleMp4InfoVFS(p4VarC.getPath()) + " \nisH265:" + ((ISightJNIService) bv4.n0.c(ISightJNIService.class)).isH265VideoVFS(p4VarC.getPath()), null, 4, null);
                    break;
                }
                break;
            case 5:
                if (q04Var != null) {
                    oe2.p4 p4VarC2 = ej2.h.f221756a.c(feed.getItemId(), q04Var, false);
                    String str2 = "path:" + p4VarC2.getPath() + " \nsize:" + com.tencent.mm.sdk.platformtools.x8.e0(com.tencent.mm.vfs.w6.l(p4VarC2.getPath())) + "\nmediaId:" + p4VarC2.f319079e.getString(9) + "\nurl=" + q04Var.getString(0);
                    Intent intent = new Intent();
                    WXFileObject wXFileObject = new WXFileObject();
                    wXFileObject.setFilePath(p4VarC2.getPath());
                    WXMediaMessage wXMediaMessage = new WXMediaMessage();
                    wXMediaMessage.mediaObject = wXFileObject;
                    com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(p4VarC2.getPath());
                    String str3 = z7VarA.f199965f;
                    if (str3 != null) {
                        String strK = com.tencent.mm.vfs.e8.k(str3, false, false);
                        if (!z7VarA.f199965f.equals(strK)) {
                            z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    }
                    String strSubstring = z7VarA.f199965f;
                    int iLastIndexOf = strSubstring.lastIndexOf("/");
                    if (iLastIndexOf >= 0) {
                        strSubstring = strSubstring.substring(iLastIndexOf + 1);
                    }
                    wXMediaMessage.title = strSubstring;
                    com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                    long j16 = 0;
                    if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
                        j16 = x1VarM.f199919c;
                    }
                    wXMediaMessage.description = com.tencent.mm.sdk.platformtools.x8.e0(j16);
                    intent.putExtra("Select_Conv_Type", 3);
                    intent.putExtra("select_is_ret", true);
                    intent.putExtra("Retr_Msg_Type", 2);
                    kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
                    oq4.l.x((MMFragmentActivity) context, ".ui.transmit.SelectConversationUI", intent, 1004, new i9(wXMediaMessage, str2));
                    break;
                }
                break;
            case 6:
                StringBuilder sb7 = new StringBuilder("friendLikeCount=" + feed.getFeedObject().getFeedObject().getFriendLikeCount() + " incFriendLikeCount=" + feed.getFeedObject().getFeedObject().getIncFriendLikeCount() + '\n');
                LinkedList<FinderCommentInfo> likeList = feed.getFeedObject().getFeedObject().getLikeList();
                kotlin.jvm.internal.o.f(likeList, "getLikeList(...)");
                for (FinderCommentInfo finderCommentInfo : likeList) {
                    sb7.append(finderCommentInfo.getNickname());
                    sb7.append("=");
                    sb7.append(com.tencent.mm.sdk.platformtools.x8.v(finderCommentInfo.getCreatetime()));
                    sb7.append("\n");
                }
                Context context5 = this.f126743d;
                String string2 = sb7.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                jl2.j.b(jVar, context5, string2, null, 4, null);
                break;
            case 8:
                if (q04Var != null) {
                    FinderObject feedObject = feed.getFeedObject().getFeedObject();
                    n9Var.getClass();
                    kotlin.jvm.internal.o.g(context, "context");
                    kotlin.jvm.internal.o.g(feedObject, "feedObject");
                    kotlin.jvm.internal.o.g(holder, "holder");
                    LinkedList linkedList = new LinkedList();
                    LinkedList linkedList2 = new LinkedList();
                    LinkedList<v72> list = q04Var.getList(44);
                    kotlin.jvm.internal.o.f(list, "getHdr_spec(...)");
                    for (v72 v72Var : list) {
                        String string3 = v72Var.getString(0);
                        if (string3 == null) {
                            string3 = "unknown-hdr";
                        }
                        linkedList.add(string3);
                        linkedList2.add(zi2.m.b(v72Var));
                    }
                    LinkedList list2 = q04Var.getList(15);
                    kotlin.jvm.internal.o.f(list2, "getSpec(...)");
                    Iterator it = list2.iterator();
                    while (true) {
                        String str4 = "unknown-sdr";
                        if (it.hasNext()) {
                            v72 v72Var2 = (v72) it.next();
                            String string4 = v72Var2.getString(0);
                            if (string4 != null) {
                                str4 = string4;
                            }
                            linkedList.add(str4);
                            linkedList2.add(zi2.m.b(v72Var2));
                        } else {
                            LinkedList<y51> list3 = q04Var.getList(43);
                            kotlin.jvm.internal.o.f(list3, "getHls_spec(...)");
                            for (y51 y51Var : list3) {
                                String string5 = y51Var.getString(0);
                                if (string5 == null) {
                                    string5 = "unknown-sdr";
                                }
                                linkedList.add(string5);
                                StringBuilder sb8 = new StringBuilder("Spec[");
                                sb8.append(y51Var.getString(0));
                                sb8.append(' ');
                                sb8.append(kotlin.jvm.internal.o.b(y51Var.getString(3), "h266") ? "6" : kotlin.jvm.internal.o.b(y51Var.getString(3), "h264") ? "4" : "5");
                                sb8.append("  ");
                                sb8.append(com.tencent.mm.sdk.platformtools.x8.e0(y51Var.getInteger(1)));
                                sb8.append(' ');
                                sb8.append(y51Var.getInteger(2));
                                sb8.append("  ");
                                sb8.append(y51Var.getInteger(13));
                                sb8.append(']');
                                linkedList2.add(sb8.toString());
                            }
                            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
                            h0Var.f292782d = jl2.j.c(jVar, context, linkedList2, n9.D3(holder), null, null, new m9(linkedList, holder, h0Var), 24, null);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderDebugUIC", "handleSelectSpec :" + j42.i0.m(feedObject, true), null);
                        }
                    }
                }
                break;
            case 9:
                n9Var.getClass();
                FinderVideoLayout finderVideoLayout = (FinderVideoLayout) holder.itemView.findViewById(R.id.e_k);
                if (finderVideoLayout != null && (finderVideoLayout.getVideoView() instanceof FinderThumbPlayerProxy)) {
                    xm2.o9 videoView = finderVideoLayout.getVideoView();
                    kotlin.jvm.internal.o.e(videoView, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy");
                    StringBuilder sb9 = new StringBuilder();
                    StringBuilder sb10 = new StringBuilder("position:");
                    xm2.y5 y5Var = ((FinderThumbPlayerProxy) videoView).M;
                    sb10.append(y5Var.f425290b);
                    sb9.append(sb10.toString());
                    sb9.append("\n");
                    sb9.append("decodeType:" + y5Var.f425291c);
                    sb9.append("\n");
                    sb9.append("preloadType:" + y5Var.f425292d);
                    sb9.append("\n");
                    sb9.append("firstFrameTime:" + y5Var.f425293e);
                    sb9.append("\n");
                    sb9.append("viewType:" + y5Var.f425295g);
                    sb9.append("\n");
                    sb9.append("specType:" + y5Var.f425296h);
                    sb9.append("\n");
                    oh5.o oVar = (oh5.o) ((dz0.w6) bv4.n0.c(dz0.w6.class)).Qd().f445045r.get(y5Var.f425289a);
                    sb9.append("preloadMaxBitRate:" + (oVar != null ? (int) ((Number) oVar.f319917f).longValue() : 0));
                    sb9.append("\n");
                    sb9.append("videoBitRate:" + y5Var.f425297i);
                    sb9.append("\n");
                    ((dz0.w6) bv4.n0.c(dz0.w6.class)).xd().getClass();
                    long j17 = com.tencent.mm.sdk.platformtools.n8.f182379t;
                    long jE = ((dz0.w6) bv4.n0.c(dz0.w6.class)).xd().e();
                    long j18 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).xd().f232204d;
                    long j19 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).xd().f232204d;
                    sb9.append("global rx:" + j17);
                    sb9.append("\n");
                    sb9.append("cdn    rx:" + jE + " gap:" + (j17 - jE));
                    sb9.append("\n");
                    sb9.append("finder rx:" + j18 + " gap:" + (jE - j18));
                    sb9.append("\n");
                    sb9.append("report rx:" + j19 + " gap:" + (j18 - j19));
                    Activity context6 = n9Var.getContext();
                    String string6 = sb9.toString();
                    kotlin.jvm.internal.o.f(string6, "toString(...)");
                    jl2.j.b(jVar, context6, string6, null, 4, null);
                }
                break;
            case 10:
                n9Var.getClass();
                kotlin.jvm.internal.o.g(context, "context");
                kotlin.jvm.internal.o.g(feed, "feed");
                kotlin.jvm.internal.o.g(holder, "holder");
                hj2.c cVar = hj2.c.f262138a;
                List list4 = hj2.d.f262143a;
                int iC = ph5.b1.c(ph5.d0.q(list4, 10));
                if (iC < 16) {
                    iC = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
                for (Object obj : list4) {
                    linkedHashMap.put(((hj2.b) obj).f262134a, obj);
                }
                List listQ0 = ph5.n0.Q0(linkedHashMap.keySet());
                jl2.j.c(jVar, context, listQ0, "\u7ec4\u4ef6\u4f18\u5148\u7ea7", null, null, new l9(linkedHashMap, listQ0, context, n9Var, holder, feed), 24, null);
                break;
            case 11:
                n9Var.getClass();
                k9 k9Var = new k9(context, holder);
                kotlin.jvm.internal.o.g(context, "context");
                EditText editText = new EditText(context);
                editText.setGravity(3);
                editText.setTextSize(1, 14.0f);
                editText.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                editText.setTextColor(context.getResources().getColor(R.color.f5));
                editText.setTypeface(Typeface.MONOSPACE);
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.j_);
                editText.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
                tw4.e1.q(context, "\u89c6\u9891\u53f7\u6d4b\u8bd5", editText, "\u786e\u5b9a", "\u53d6\u6d88", new jl2.g(k9Var, editText), jl2.f.f280877d);
                break;
            case 12:
                jl2.j.b(jVar, this.f126743d, c52.b.f19625a.f(this.f126743d, this.f126745f, 0L, 58), null, 4, null);
                break;
        }
    }
}
