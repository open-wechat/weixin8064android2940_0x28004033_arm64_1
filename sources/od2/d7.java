package od2;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.button.WeButton;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.rl;
import wq4.uq1;
import wq4.y36;

/* loaded from: classes9.dex */
public final class d7 extends c75.q0 {

    /* renamed from: h */
    public final Context f318082h;

    /* renamed from: i */
    public final k72.r0 f318083i;

    /* renamed from: m */
    public final int f318084m;

    /* renamed from: n */
    public wq4.p4 f318085n;

    /* renamed from: o */
    public y36 f318086o;

    /* renamed from: p */
    public rl f318087p;

    /* renamed from: q */
    public final int f318088q;

    /* renamed from: r */
    public String f318089r;

    /* renamed from: s */
    public final List f318090s;

    public d7(Context context, k72.r0 controller, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f318082h = context;
        this.f318083i = controller;
        this.f318084m = i16;
        this.f318085n = wq4.p4.AddSongSourceType_MusicBoard;
        this.f318088q = context.getResources().getColor(R.color.su);
        this.f318089r = "";
        this.f318090s = new ArrayList();
    }

    public final void A(List songList, String searchKey) {
        kotlin.jvm.internal.o.g(songList, "songList");
        kotlin.jvm.internal.o.g(searchKey, "searchKey");
        this.f318089r = searchKey;
        List list = this.f318090s;
        int size = ((ArrayList) list).size() - 1;
        if (size < 0) {
            size = 0;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(songList, 10));
        Iterator it = songList.iterator();
        while (it.hasNext()) {
            uq1 info = (uq1) it.next();
            w6 w6Var = w6.f318660d;
            kotlin.jvm.internal.o.g(info, "info");
            x4 x4Var = new x4(null, null, null, null, 0, null, 0, 0, 0, false, 0, 2047, null);
            x4Var.f318682a = info.f411870d;
            x4Var.f318683b = info.f411871e;
            x4Var.f318684c = info.f411872f;
            x4Var.f318685d = info.f411873g;
            x4Var.f318686e = info.f411874h;
            x4Var.f318687f = info.f411875i;
            x4Var.f318688g = info.f411876m;
            x4Var.f318689h = info.f411877n;
            x4Var.f318690i = info.f411878o;
            arrayList.add(new x6(w6Var, x4Var));
        }
        ((ArrayList) list).addAll(size, arrayList);
        notifyItemRangeInserted(size, songList.size());
    }

    public final void C(int i16, x4 songInfo) throws JSONException {
        String str;
        String str2;
        String str3;
        String str4;
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        if (md2.k4.f304092a.B1()) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            yc2.i4 i4Var = yc2.i4.R1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", i16);
            jSONObject.put("element", 3);
            jSONObject.put("song_id", songInfo.f318682a);
            jSONObject.put("song_name", songInfo.f318683b);
            jSONObject.put("duration", songInfo.f318686e);
            jSONObject.put("singer_mid", songInfo.f318684c);
            jSONObject.put("singer_name", songInfo.f318685d);
            rl rlVar = this.f318087p;
            if (rlVar != null) {
                jSONObject.put("tab_id", rlVar.f409145d);
            }
            rl rlVar2 = this.f318087p;
            if (rlVar2 != null && (str4 = rlVar2.f409146e) != null) {
                jSONObject.put("tab_name", str4);
            }
            y36 y36Var = this.f318086o;
            if (y36Var != null) {
                jSONObject.put("tab_sub_id", y36Var.f414877d);
            }
            y36 y36Var2 = this.f318086o;
            if (y36Var2 != null && (str3 = y36Var2.f414878e) != null) {
                jSONObject.put("tab_sub_name", str3);
            }
            qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
            return;
        }
        bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC2;
        yc2.q3 q3Var = yc2.q3.f434358i2;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", i16);
        jSONObject2.put("element", 3);
        jSONObject2.put("song_id", songInfo.f318682a);
        jSONObject2.put("song_name", songInfo.f318683b);
        jSONObject2.put("duration", songInfo.f318686e);
        jSONObject2.put("singer_mid", songInfo.f318684c);
        jSONObject2.put("singer_name", songInfo.f318685d);
        rl rlVar3 = this.f318087p;
        if (rlVar3 != null) {
            jSONObject2.put("tab_id", rlVar3.f409145d);
        }
        rl rlVar4 = this.f318087p;
        if (rlVar4 != null && (str2 = rlVar4.f409146e) != null) {
            jSONObject2.put("tab_name", str2);
        }
        y36 y36Var3 = this.f318086o;
        if (y36Var3 != null) {
            jSONObject2.put("tab_sub_id", y36Var3.f414877d);
        }
        y36 y36Var4 = this.f318086o;
        if (y36Var4 != null && (str = y36Var4.f414878e) != null) {
            jSONObject2.put("tab_sub_name", str);
        }
        yc2.p0.Ma(p0Var, q3Var, jSONObject2.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void F(List songList, boolean z16, String searchKey) {
        kotlin.jvm.internal.o.g(songList, "songList");
        kotlin.jvm.internal.o.g(searchKey, "searchKey");
        this.f318089r = searchKey;
        List list = this.f318090s;
        ((ArrayList) list).clear();
        ArrayList arrayList = new ArrayList(ph5.d0.q(songList, 10));
        Iterator it = songList.iterator();
        while (it.hasNext()) {
            uq1 info = (uq1) it.next();
            w6 w6Var = w6.f318660d;
            kotlin.jvm.internal.o.g(info, "info");
            x4 x4Var = new x4(null, null, null, null, 0, null, 0, 0, 0, false, 0, 2047, null);
            x4Var.f318682a = info.f411870d;
            x4Var.f318683b = info.f411871e;
            x4Var.f318684c = info.f411872f;
            x4Var.f318685d = info.f411873g;
            x4Var.f318686e = info.f411874h;
            x4Var.f318687f = info.f411875i;
            x4Var.f318688g = info.f411876m;
            x4Var.f318689h = info.f411877n;
            x4Var.f318690i = info.f411878o;
            arrayList.add(new x6(w6Var, x4Var));
        }
        ((ArrayList) list).addAll(arrayList);
        if ((!songList.isEmpty()) && z16) {
            ((ArrayList) list).add(new x6(w6.f318661e, null));
        }
        notifyDataSetChanged();
    }

    public final void G(View view, boolean z16) {
        if (z16) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongListAdapter", "setViewVisible", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongListAdapter", "setViewVisible", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongListAdapter", "setViewVisible", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongListAdapter", "setViewVisible", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f318090s).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((x6) ((ArrayList) this.f318090s).get(i16)).f318694a.ordinal();
    }

    @Override // c75.q0
    public void v(c75.r0 holder, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        List list = this.f318090s;
        if (((x6) ((ArrayList) list).get(i16)).f318694a != w6.f318660d) {
            return;
        }
        y6 y6Var = (y6) holder;
        x4 x4Var = ((x6) ((ArrayList) list).get(i16)).f318695b;
        if (x4Var == null) {
            return;
        }
        String str = x4Var.f318685d;
        CharSequence string = y6Var.itemView.getContext().getResources().getString(R.string.d4r, str, xi0.m.f423963a.b(x4Var.f318686e, ":"));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String str2 = x4Var.f318683b;
        TextView textView = y6Var.f318725e;
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context, str2, textSize);
        if (!(str == null || str.length() == 0)) {
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            float textSize2 = textView.getTextSize();
            ((w90.e) xVar2).getClass();
            string = com.tencent.mm.pluginsdk.ui.span.a0.j(context2, string, textSize2);
        }
        oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
        oe2.z3 z3Var = new oe2.z3(x4Var.f318687f, f40.f119622f);
        ij0.f fVar = new ij0.f();
        fVar.f270473g = R.drawable.co_;
        gj0.c cVarB = m1Var.b(z3Var, fVar.a());
        MMRoundCornerImageView mMRoundCornerImageView = y6Var.f318727g;
        kotlin.jvm.internal.o.f(mMRoundCornerImageView, "<get-songCover>(...)");
        ((gj0.b) cVarB).b(mMRoundCornerImageView, true);
        String string2 = spannableStringJ.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        String str3 = this.f318089r;
        int i17 = this.f318088q;
        textView.setText(e7.a(string2, str3, i17));
        y6Var.f318726f.setText(e7.a(string.toString(), this.f318089r, i17));
        WeButton weButton = y6Var.f318728h;
        kotlin.jvm.internal.o.f(weButton, "<get-btnRequestSong>(...)");
        G(weButton, !x4Var.a());
        TextView textView2 = y6Var.f318730m;
        kotlin.jvm.internal.o.f(textView2, "<get-tvHasReqeusted>(...)");
        G(textView2, x4Var.a());
        weButton.setOnClickListener(new c7(this, x4Var, y6Var));
    }

    @Override // c75.q0
    public void w(c75.r0 holder, int i16, List payloads) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        v(holder, i16);
    }

    @Override // c75.q0
    public c75.r0 x(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        w6 w6Var = w6.f318660d;
        Context context = this.f318082h;
        if (i16 == 0) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.dsi, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new y6(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.ami, parent, false);
        kotlin.jvm.internal.o.d(viewInflate2);
        return new v6(this, viewInflate2);
    }
}
