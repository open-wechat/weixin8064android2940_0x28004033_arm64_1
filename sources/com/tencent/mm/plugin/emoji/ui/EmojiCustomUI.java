package com.tencent.mm.plugin.emoji.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.mmdata.rpt.CustomEmotionRecognitionSwitchStruct;
import com.tencent.mm.autogen.mmdata.rpt.EmoticonManageDetailStruct;
import com.tencent.mm.plugin.emoji.ui.widget.EmojiDragStackView;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class EmojiCustomUI extends MMActivity implements AdapterView.OnItemClickListener, com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int Y = 0;
    public View A;
    public View B;
    public TextView C;
    public View D;
    public qu1.d E;
    public ImageView I;

    /* renamed from: J */
    public View f92318J;
    public ImageView K;
    public Button L;
    public TextView M;
    public qu1.x U;
    public EmojiInfo V;
    public EmojiInfo W;

    /* renamed from: f */
    public RecyclerView f92320f;

    /* renamed from: g */
    public gu1.e f92321g;

    /* renamed from: h */
    public GridLayoutManager f92322h;

    /* renamed from: i */
    public com.tencent.mm.plugin.emoji.model.a f92323i;

    /* renamed from: m */
    public View f92324m;

    /* renamed from: o */
    public View f92326o;

    /* renamed from: p */
    public Button f92327p;

    /* renamed from: q */
    public ProgressDialog f92328q;

    /* renamed from: v */
    public jq.b1 f92333v;

    /* renamed from: x */
    public qu1.e f92335x;

    /* renamed from: y */
    public EmojiDragStackView f92336y;

    /* renamed from: z */
    public View f92337z;

    /* renamed from: e */
    public p0 f92319e = p0.NORMAL;

    /* renamed from: n */
    public final jq.r0 f92325n = jq.r0.f281995d;

    /* renamed from: r */
    public boolean f92329r = false;

    /* renamed from: s */
    public o0 f92330s = o0.EMPTY;

    /* renamed from: t */
    public ArrayList f92331t = new ArrayList();

    /* renamed from: u */
    public int f92332u = 0;

    /* renamed from: w */
    public boolean f92334w = false;
    public int F = -1;
    public final EmoticonManageDetailStruct G = new EmoticonManageDetailStruct();
    public boolean H = false;
    public boolean N = false;
    public final View.OnClickListener P = new d0(this);
    public final ht4.o0 Q = new g0(this);
    public final jq.e0 R = new h0(this);
    public final com.tencent.mm.sdk.platformtools.q3 S = new i0(this);
    public final dq.p T = new dq.p();
    public com.tencent.mm.ui.widget.dialog.r3 X = null;

    public static void K6(EmojiCustomUI emojiCustomUI) {
        emojiCustomUI.getClass();
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_custom_emoticon_post_entrance_andr, false) && emojiCustomUI.N && emojiCustomUI.f92332u == 0) {
            ArrayList arrayList = emojiCustomUI.f92321g.f255292e;
            if (arrayList == null || arrayList.size() < 2) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.emoji.EmojiCustomUI", "oldData is too short ", null);
                return;
            }
            dq.u0 u0Var = (dq.u0) arrayList.get(1);
            if (u0Var instanceof dq.g) {
                dq.g gVar = (dq.g) u0Var;
                IEmojiInfo iEmojiInfo = gVar.f215331b;
                if (iEmojiInfo instanceof EmojiInfo) {
                    EmojiInfo emojiInfo = (EmojiInfo) iEmojiInfo;
                    if (TextUtils.isEmpty(emojiInfo.getMd5())) {
                        return;
                    }
                    EmojiInfo emojiInfo2 = emojiCustomUI.W;
                    if (emojiInfo2 == null || emojiInfo2.getMd5() == null || !emojiCustomUI.W.getMd5().equals(emojiInfo.getMd5())) {
                        boolean z16 = emojiCustomUI.W == null;
                        emojiCustomUI.W = emojiInfo;
                        View view = emojiCustomUI.f92318J;
                        if (view != null) {
                            ArrayList arrayList2 = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList2.add(0);
                            Collections.reverse(arrayList2);
                            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "showPostEmoticonEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                            ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "showPostEmoticonEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                        if (emojiCustomUI.I != null) {
                            up.h.f374649a.c((EmojiInfo) gVar.f215331b, new x(emojiCustomUI, z16));
                        }
                        HashMap map = new HashMap();
                        map.put("emo_cnt", 1);
                        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("add_single_emo_page_bar", "view_exp", map, 35262);
                    }
                }
            }
        }
    }

    public static List L6(List list) {
        return ph5.n0.j0(list, new EmojiCustomUI$$m());
    }

    public final dq.u0 M6(List list, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            dq.u0 u0Var = (dq.u0) it.next();
            if ((u0Var instanceof dq.g) && ((dq.g) u0Var).f215331b.getMd5().equals(str)) {
                return u0Var;
            }
        }
        return null;
    }

    public final void N6(boolean z16) {
        this.H = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiCustomUI", "freezeDataUpdate(%s)", String.valueOf(z16));
    }

    public final void O6() {
        List listL6 = L6(this.f92331t);
        ArrayList arrayList = this.f92321g.f255292e;
        for (int i16 = 0; i16 < this.f92322h.getChildCount(); i16++) {
            int position = this.f92322h.getPosition(this.f92322h.getChildAt(i16));
            dq.u0 u0Var = (dq.u0) arrayList.get(position);
            if (u0Var instanceof dq.g) {
                if (((ArrayList) listL6).contains(((dq.g) u0Var).f215331b.getMd5())) {
                    this.f92321g.notifyItemChanged(position);
                }
            }
        }
    }

    public final void P6() {
        ArrayList arrayList = this.f92331t;
        if (arrayList != null) {
            arrayList.clear();
            this.f92321g.F(this.f92331t);
        }
        U6();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiCustomUI", "clear md5 list. updateMode NORMAL", null);
    }

    public final void Q6(o0 o0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiCustomUI", "dz[updateButtonType,button type:%s]", o0Var.toString());
        this.f92330s = o0Var;
        int iOrdinal = o0Var.ordinal();
        if (iOrdinal == 0) {
            this.f92327p.setVisibility(0);
            this.f92327p.setText(R.string.c06);
        } else if (iOrdinal == 1) {
            this.f92327p.setVisibility(0);
            this.f92327p.setText(R.string.c07);
        } else {
            if (iOrdinal != 2) {
                return;
            }
            this.f92327p.setVisibility(4);
        }
    }

    public void R6() {
        if (this.f92319e == p0.EDIT) {
            ArrayList arrayList = this.f92331t;
            int size = arrayList == null ? 0 : arrayList.size();
            if (size > 0) {
                this.C.setText(getResources().getString(R.string.bwn, Integer.valueOf(size)));
                this.C.setEnabled(true);
                this.B.setEnabled(true);
            } else {
                this.C.setText(getResources().getString(R.string.t0));
                this.C.setEnabled(false);
                this.B.setEnabled(false);
            }
            U6();
        }
    }

    public void S6() {
        View view = this.f92324m;
        int i16 = this.f92319e == p0.EDIT ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void T6(p0 p0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiCustomUI", "updateMode: %s -> %s", this.f92319e.name(), p0Var.name());
        System.currentTimeMillis();
        this.f92319e = p0Var;
        gu1.e eVar = this.f92321g;
        eVar.getClass();
        eVar.f256105g = p0Var;
        int iOrdinal = p0Var.ordinal();
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.S;
        if (iOrdinal == 0) {
            setBackBtn(new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$s
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    int i16 = EmojiCustomUI.Y;
                    EmojiCustomUI emojiCustomUI = this.f92358d;
                    emojiCustomUI.getClass();
                    kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
                    aVar.pe(emojiCustomUI.getController().f199222J, "emoji_close");
                    kq1.a aVar2 = (kq1.a) aVar.ae(emojiCustomUI.getController().f199222J, 8, 28444);
                    aVar2.Fd(emojiCustomUI.getController().f199222J, "view_clk", new HashMap());
                    aVar2.hc("view_clk", emojiCustomUI.getController().f199222J, new HashMap(), 28444);
                    emojiCustomUI.finish();
                    return true;
                }
            });
            setBackBtnVisible(true);
            kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar.pe(getController().f199222J, "emoji_manage_finish");
            aVar.ae(getController().f199222J, 8, 28444);
            aVar.Fd(getController().f199222J, "view_clk", new HashMap());
            enableBackMenu(true);
            addTextOptionMenu(0, getString(R.string.byj), new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$t
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    int i16 = EmojiCustomUI.Y;
                    p0 p0Var2 = p0.EDIT;
                    EmojiCustomUI emojiCustomUI = this.f92359d;
                    emojiCustomUI.T6(p0Var2);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11596, 1);
                    emojiCustomUI.f92321g.notifyDataSetChanged();
                    return true;
                }
            });
            this.f92320f.post(new Runnable() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$u
                @Override // java.lang.Runnable
                public final void run() {
                    int i16 = EmojiCustomUI.Y;
                    View view = this.f92360d.getController().F(0).f197817j;
                    kq1.a aVar2 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
                    aVar2.pe(view, "emoji_tidyup");
                    ((kq1.a) aVar2.ae(view, 8, 28444)).Fd(view, "view_clk", new HashMap());
                }
            });
            View view = this.f92324m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (!w4.s(this) && q3Var != null) {
                q3Var.sendEmptyMessageDelayed(1003, 0);
            }
            P6();
            S6();
            this.f92335x.h();
            this.f92321g.notifyItemChanged(0);
            int iA = s65.x.a(this, 4.0f);
            int iA2 = s65.x.a(this, 8.0f);
            this.f92320f.scrollBy(0, -(iA2 - this.f92320f.getPaddingTop()));
            this.f92320f.setPadding(iA, iA2, iA, iA2);
            View view2 = this.f92337z;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            EmojiDragStackView emojiDragStackView = this.f92336y;
            emojiDragStackView.removeAllViews();
            emojiDragStackView.setVisibility(8);
            gu1.e eVar2 = this.f92321g;
            eVar2.notifyItemRangeChanged(0, eVar2.getItemCount());
            View view3 = this.f92324m;
            TypedValue typedValue = new TypedValue();
            getTheme().resolveAttribute(R.attr.gq, typedValue, true);
            int i16 = typedValue.resourceId;
            Object obj = u3.j.f369215a;
            view3.setBackground(u3.e.b(this, i16));
            View view4 = this.D;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.E.f340177d = false;
            N6(false);
            this.f92321g.notifyDataSetChanged();
        } else if (iOrdinal == 1) {
            setBackBtnVisible(false);
            addTextOptionMenu(0, getString(R.string.sg), new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$v
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    int i17 = EmojiCustomUI.Y;
                    this.f92361d.T6(p0.NORMAL);
                    return true;
                }
            });
            this.f92320f.post(new Runnable() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$w
                @Override // java.lang.Runnable
                public final void run() {
                    int i17 = EmojiCustomUI.Y;
                    View view5 = this.f92362d.getController().F(0).f197817j;
                    kq1.a aVar2 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
                    aVar2.pe(view5, "emoji_tidyup_cancel");
                    ((kq1.a) aVar2.ae(view5, 8, 28444)).Fd(view5, "view_clk", new HashMap());
                }
            });
            View view5 = this.f92324m;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (q3Var != null) {
                q3Var.sendEmptyMessageDelayed(1003, 0);
            }
            R6();
            S6();
            int iA3 = s65.x.a(this, 4.0f);
            int iA4 = s65.x.a(this, 8.0f);
            this.f92320f.scrollBy(0, -(iA4 - this.f92320f.getPaddingTop()));
            this.f92320f.setPadding(iA3, iA4, iA3, iA4);
            this.f92321g.notifyItemChanged(0);
            View view6 = this.A;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view6, arrayList5.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view7 = this.B;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view7, arrayList6.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.C.setVisibility(0);
            EmojiDragStackView emojiDragStackView2 = this.f92336y;
            emojiDragStackView2.removeAllViews();
            emojiDragStackView2.setVisibility(8);
            this.f92335x.h();
            View view8 = this.f92337z;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(view8, arrayList7.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view9 = this.f92324m;
            TypedValue typedValue2 = new TypedValue();
            getTheme().resolveAttribute(R.attr.gq, typedValue2, true);
            int i17 = typedValue2.resourceId;
            Object obj2 = u3.j.f369215a;
            view9.setBackground(u3.e.b(this, i17));
            View view10 = this.D;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view10, arrayList8.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.E.f340177d = true;
        } else if (iOrdinal == 2) {
            S6();
            this.f92335x.h();
            this.f92321g.notifyItemChanged(0);
        } else if (iOrdinal == 3) {
            S6();
        } else if (iOrdinal == 4) {
            Object[] objArr = new Object[1];
            ArrayList arrayList9 = this.f92331t;
            objArr[0] = Integer.valueOf(arrayList9 == null ? 0 : arrayList9.size());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiCustomUI", "start dragging emojis: %d", objArr);
            ArrayList arrayList10 = this.f92331t;
            if (arrayList10 != null && !arrayList10.isEmpty()) {
                N6(true);
                setBackBtnVisible(false);
                RecyclerView recyclerView = this.f92320f;
                recyclerView.setPadding(recyclerView.getPaddingLeft(), this.f92320f.getPaddingTop(), this.f92320f.getPaddingRight(), s65.x.a(this, 240.0f));
                removeOptionMenu(0);
                View view11 = this.A;
                ArrayList arrayList11 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList11.add(0);
                Collections.reverse(arrayList11);
                ie0.a.d(view11, arrayList11.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view11.setVisibility(((Integer) arrayList11.get(0)).intValue());
                ie0.a.f(view11, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view12 = this.B;
                ArrayList arrayList12 = new ArrayList();
                arrayList12.add(8);
                Collections.reverse(arrayList12);
                ie0.a.d(view12, arrayList12.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view12.setVisibility(((Integer) arrayList12.get(0)).intValue());
                ie0.a.f(view12, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.C.setVisibility(8);
                View view13 = this.f92337z;
                ArrayList arrayList13 = new ArrayList();
                arrayList13.add(0);
                Collections.reverse(arrayList13);
                ie0.a.d(view13, arrayList13.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view13.setVisibility(((Integer) arrayList13.get(0)).intValue());
                ie0.a.f(view13, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f92320f.getViewTreeObserver().addOnGlobalLayoutListener(new z(this));
                this.f92324m.setBackground(null);
                View view14 = this.D;
                ArrayList arrayList14 = new ArrayList();
                arrayList14.add(0);
                Collections.reverse(arrayList14);
                ie0.a.d(view14, arrayList14.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view14.setVisibility(((Integer) arrayList14.get(0)).intValue());
                ie0.a.f(view14, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "updateMode", "(Lcom/tencent/mm/plugin/emoji/ui/EmojiCustomUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.E.f340177d = false;
            }
        }
        this.f92323i.i(true);
        this.f92323i.e();
        System.currentTimeMillis();
    }

    public final void U6() {
        ArrayList arrayList = this.f92331t;
        int size = arrayList == null ? 0 : arrayList.size();
        if (size != 0) {
            setMMTitle(getResources().getString(R.string.bxw, Integer.valueOf(size)));
        } else if (this.f92332u == 0) {
            setMMTitle(getString(R.string.bvn, Integer.valueOf(this.f92323i.b().a())));
        } else {
            setMMTitle(getString(R.string.bv3, Integer.valueOf(this.f92323i.b().a())));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a6c;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        TextView textView;
        this.f92326o = findViewById(R.id.nui);
        Button button = (Button) findViewById(R.id.nub);
        this.f92327p = button;
        button.setOnClickListener(this.P);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.dan);
        this.f92320f = recyclerView;
        recyclerView.setFocusable(false);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 5);
        this.f92322h = gridLayoutManager;
        gridLayoutManager.B = new j0(this);
        this.f92320f.setLayoutManager(this.f92322h);
        qu1.e eVar = new qu1.e(this.f92320f, 5, false);
        this.f92335x = eVar;
        this.f92320f.N(eVar);
        if (this.f92332u == 0) {
            this.I = (ImageView) findViewById(R.id.tn5);
            this.f92318J = findViewById(R.id.sqe);
            this.K = (ImageView) findViewById(R.id.t80);
            this.L = (Button) findViewById(R.id.t81);
            this.M = (TextView) findViewById(R.id.tnc);
            if (oj.C() && (textView = this.M) != null) {
                textView.setTextColor(Color.parseColor("#CCFFFFFF"));
            }
            View view = this.f92318J;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.M.setVisibility(8);
            this.L.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws JSONException {
                    String md52;
                    int i16 = EmojiCustomUI.Y;
                    EmojiCustomUI emojiCustomUI = this.f92339d;
                    emojiCustomUI.getClass();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(view2);
                    Object[] array = arrayList2.toArray();
                    arrayList2.clear();
                    ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", emojiCustomUI, array);
                    i40.d0 d0Var = new i40.d0();
                    d0Var.f266620a = "wxalite3781e0acb99de51167d8cc934ce9f490";
                    d0Var.f266621b = "pages/login";
                    EmojiInfo emojiInfo = emojiCustomUI.W;
                    if (emojiInfo != null) {
                        md52 = emojiInfo.getMd5();
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiCustomUI", "no emoji info found", null);
                        md52 = "";
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("md5", md52);
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(jSONObject);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("imageInfoList", jSONArray);
                        d0Var.f266622c = jSONObject2.toString();
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.emoji.EmojiCustomUI", "tyr json error %s", e16.getMessage());
                    }
                    final com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
                    sVar.f135537e = "wxalite3781e0acb99de51167d8cc934ce9f490";
                    sVar.f135536d = new com.tencent.mm.plugin.lite.r() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$h
                        @Override // com.tencent.mm.plugin.lite.r
                        public final boolean onDispatch(long j16, String str, Object obj, int i17) throws JSONException {
                            int i18 = EmojiCustomUI.Y;
                            if (obj != null && str != null && str.equals("getImageLocalIdByMd5") && (obj instanceof JSONObject)) {
                                String strOptString = ((JSONObject) obj).optString("md5");
                                if (TextUtils.isEmpty(strOptString)) {
                                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.emoji.EmojiCustomUI", "no found md5", null);
                                } else {
                                    EmojiInfo emojiInfoN = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).N(strOptString);
                                    if (emojiInfoN != null) {
                                        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
                                        com.tencent.mm.plugin.lite.s sVar2 = sVar;
                                        String str2 = sVar2.f135537e;
                                        long j17 = sVar2.f135535c;
                                        String strB0 = emojiInfoN.b0();
                                        ((com.tencent.mm.feature.lite.i) g0Var).getClass();
                                        String strGenerateLiteAppLocalId = LiteAppCenter.generateLiteAppLocalId(j17, str2, strB0);
                                        JSONObject jSONObject3 = new JSONObject();
                                        try {
                                            jSONObject3.put(gl.d4.COL_LOCALID, strGenerateLiteAppLocalId);
                                            sVar2.c(j16, i17, jSONObject3.toString());
                                        } catch (Exception e17) {
                                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.emoji.EmojiCustomUI", "to json error " + e17.getMessage(), null);
                                            sVar2.c(j16, i17, "");
                                        }
                                        return true;
                                    }
                                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.emoji.EmojiCustomUI", "emoji is null. md5:%s", null);
                                }
                            }
                            return false;
                        }
                    };
                    d0Var.f266642w = sVar;
                    ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).de(emojiCustomUI, d0Var, new y(emojiCustomUI, d0Var));
                    View view3 = emojiCustomUI.f92318J;
                    if (view3 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList3.add(8);
                        Collections.reverse(arrayList3);
                        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "toPostEmoticonLiteApp", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(view3, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "toPostEmoticonLiteApp", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    TextView textView2 = emojiCustomUI.M;
                    if (textView2 != null) {
                        textView2.setVisibility(8);
                    }
                    ImageView imageView = emojiCustomUI.I;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    HashMap map = new HashMap();
                    map.put("emo_cnt", 1);
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("add_single_emo_page_bar_publish", "view_clk", map, 35262);
                    ie0.a.h(emojiCustomUI, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            this.L.setOnTouchListener(new View.OnTouchListener() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$c
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    int i16 = EmojiCustomUI.Y;
                    EmojiCustomUI emojiCustomUI = this.f92340d;
                    emojiCustomUI.getClass();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(view2);
                    arrayList2.add(motionEvent);
                    Object[] array = arrayList2.toArray();
                    arrayList2.clear();
                    ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", emojiCustomUI, array);
                    if (motionEvent.getAction() == 0) {
                        emojiCustomUI.L.setTextColor(Color.parseColor("#cc576b95"));
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        emojiCustomUI.L.setTextColor(emojiCustomUI.getResources().getColor(R.color.Link_100));
                    }
                    ie0.a.i(false, emojiCustomUI, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    return false;
                }
            });
            this.K.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i16 = EmojiCustomUI.Y;
                    EmojiCustomUI emojiCustomUI = this.f92341d;
                    emojiCustomUI.getClass();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(view2);
                    Object[] array = arrayList2.toArray();
                    arrayList2.clear();
                    ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", emojiCustomUI, array);
                    View view3 = emojiCustomUI.f92318J;
                    if (view3 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList3.add(8);
                        Collections.reverse(arrayList3);
                        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "closePostEmoticonTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(view3, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "closePostEmoticonTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    TextView textView2 = emojiCustomUI.M;
                    if (textView2 != null) {
                        textView2.setVisibility(8);
                    }
                    ImageView imageView = emojiCustomUI.I;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    HashMap map = new HashMap();
                    map.put("emo_cnt", 1);
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("add_single_emo_page_bar_close", "view_clk", map, 35262);
                    ie0.a.h(emojiCustomUI, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
        }
        gu1.e eVar2 = new gu1.e();
        this.f92321g = eVar2;
        eVar2.f255293f = new k0(this);
        this.f92320f.setAdapter(eVar2);
        if (this.f92332u == 1) {
            this.f92323i = new l0(this);
        } else {
            this.f92323i = new m0(this, true);
        }
        this.f92323i.g(new n0(this, this.f92321g));
        this.f92321g.A(this.f92323i.b().b());
        this.f92324m = findViewById(R.id.mpe);
        this.f92336y = (EmojiDragStackView) findViewById(R.id.d4i);
        this.f92337z = findViewById(R.id.ngi);
        this.D = findViewById(R.id.d4e);
        TextView textView2 = (TextView) findViewById(R.id.mpf);
        this.C = textView2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$e
            /* JADX WARN: Removed duplicated region for block: B:22:0x00b7  */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void onClick(android.view.View r24) {
                /*
                    r23 = this;
                    int r0 = com.tencent.mm.plugin.emoji.ui.EmojiCustomUI.Y
                    r0 = r23
                    com.tencent.mm.plugin.emoji.ui.EmojiCustomUI r7 = r0.f92342d
                    r7.getClass()
                    java.lang.String r1 = "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI"
                    java.lang.String r2 = "android/view/View$OnClickListener"
                    java.lang.String r3 = "onClick"
                    java.lang.String r4 = "(Landroid/view/View;)V"
                    java.util.ArrayList r5 = new java.util.ArrayList
                    r5.<init>()
                    r6 = r24
                    r5.add(r6)
                    java.lang.Object[] r6 = r5.toArray()
                    r5.clear()
                    r5 = r7
                    ie0.a.b(r1, r2, r3, r4, r5, r6)
                    r1 = 2
                    com.tencent.mm.autogen.mmdata.rpt.EmoticonManageDetailStruct r3 = r7.G
                    r3.f53291d = r1
                    java.util.ArrayList r1 = r7.f92331t
                    int r1 = r1.size()
                    long r1 = (long) r1
                    r3.f53293f = r1
                    java.util.ArrayList r1 = r7.f92331t
                    if (r1 == 0) goto Lb7
                    int r1 = r1.size()
                    if (r1 <= 0) goto Lb7
                    java.util.ArrayList r1 = r7.f92331t
                    java.util.Iterator r1 = r1.iterator()
                    r2 = 0
                    r3 = r2
                L47:
                    boolean r4 = r1.hasNext()
                    if (r4 == 0) goto L6f
                    java.lang.Object r4 = r1.next()
                    com.tencent.mm.storage.emotion.EmojiInfo r4 = (com.tencent.mm.storage.emotion.EmojiInfo) r4
                    java.lang.String r5 = r4.getMd5()
                    java.lang.String r6 = "9bd1281af3a31710a45b84d736363691"
                    boolean r5 = r6.equals(r5)
                    r6 = 1
                    if (r5 == 0) goto L61
                    r2 = r6
                L61:
                    java.lang.String r5 = "08f223fa83f1ca34e143d1e580252c7c"
                    java.lang.String r4 = r4.getMd5()
                    boolean r4 = r5.equals(r4)
                    if (r4 == 0) goto L47
                    r3 = r6
                    goto L47
                L6f:
                    if (r2 != 0) goto L73
                    if (r3 == 0) goto Lb7
                L73:
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
                    java.lang.Boolean r2 = java.lang.Boolean.valueOf(r3)
                    java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
                    java.lang.String r2 = "MicroMsg.emoji.EmojiCustomUI"
                    java.lang.String r4 = "deleteEmoji: forbid, %s, %s"
                    com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r1)
                    if (r3 == 0) goto L90
                    r1 = 2131760287(0x7f10149f, float:1.915159E38)
                    java.lang.String r1 = r7.getString(r1)
                    goto L97
                L90:
                    r1 = 2131760310(0x7f1014b6, float:1.9151637E38)
                    java.lang.String r1 = r7.getString(r1)
                L97:
                    androidx.appcompat.app.AppCompatActivity r8 = r7.getContext()
                    r2 = 2131760269(0x7f10148d, float:1.9151554E38)
                    java.lang.Object[] r1 = new java.lang.Object[]{r1}
                    java.lang.String r9 = r7.getString(r2, r1)
                    java.lang.String r10 = ""
                    java.lang.String r11 = ""
                    r1 = 2131756154(0x7f10047a, float:1.9143208E38)
                    java.lang.String r12 = r7.getString(r1)
                    r13 = 0
                    r14 = 0
                    tw4.e1.z(r8, r9, r10, r11, r12, r13, r14)
                    goto Led
                Lb7:
                    androidx.appcompat.app.AppCompatActivity r15 = r7.getContext()
                    android.content.res.Resources r1 = r7.getResources()
                    r2 = 2131760275(0x7f101493, float:1.9151566E38)
                    java.lang.String r16 = r1.getString(r2)
                    java.lang.String r17 = ""
                    android.content.res.Resources r1 = r7.getResources()
                    r2 = 2131756031(0x7f1003ff, float:1.9142958E38)
                    java.lang.String r18 = r1.getString(r2)
                    android.content.res.Resources r1 = r7.getResources()
                    r2 = 2131756005(0x7f1003e5, float:1.9142905E38)
                    java.lang.String r19 = r1.getString(r2)
                    com.tencent.mm.plugin.emoji.ui.a0 r1 = new com.tencent.mm.plugin.emoji.ui.a0
                    r1.<init>(r7)
                    r21 = 0
                    r22 = 2131102043(0x7f06095b, float:1.7816513E38)
                    r20 = r1
                    tw4.e1.A(r15, r16, r17, r18, r19, r20, r21, r22)
                Led:
                    java.lang.String r1 = "onClick"
                    java.lang.String r2 = "(Landroid/view/View;)V"
                    java.lang.String r3 = "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI"
                    java.lang.String r4 = "android/view/View$OnClickListener"
                    ie0.a.h(r7, r3, r4, r1, r2)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$e.onClick(android.view.View):void");
            }
        });
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(this.C, "emoji_select_delete");
        ((kq1.a) aVar.ae(this.C, 8, 28444)).Fd(this.C, "view_clk", new HashMap());
        View viewFindViewById = findViewById(R.id.mpd);
        this.A = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i16 = EmojiCustomUI.Y;
                EmojiCustomUI emojiCustomUI = this.f92343d;
                emojiCustomUI.getClass();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view2);
                Object[] array = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", emojiCustomUI, array);
                emojiCustomUI.T6(p0.EDIT);
                emojiCustomUI.f92321g.A(emojiCustomUI.f92323i.b().b());
                emojiCustomUI.f92321g.notifyDataSetChanged();
                ie0.a.h(emojiCustomUI, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        kq1.a aVar2 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar2.pe(this.A, "emoji_move_cancel");
        ((kq1.a) aVar2.ae(this.A, 8, 28444)).Fd(this.A, "view_clk", new HashMap());
        View viewFindViewById2 = findViewById(R.id.mpg);
        this.B = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i16 = EmojiCustomUI.Y;
                EmojiCustomUI emojiCustomUI = this.f92344d;
                emojiCustomUI.getClass();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view2);
                Object[] array = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", emojiCustomUI, array);
                emojiCustomUI.G.f53291d = 1L;
                emojiCustomUI.T6(p0.DRAGGING);
                ie0.a.h(emojiCustomUI, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        kq1.a aVar3 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar3.pe(this.B, "emoji_select_move");
        ((kq1.a) aVar3.ae(this.B, 8, 28444)).Fd(this.B, "view_clk", new HashMap());
        qu1.d dVar = new qu1.d(this);
        this.E = dVar;
        RecyclerView recyclerView2 = this.f92320f;
        u uVar = new u(this);
        kotlin.jvm.internal.o.g(recyclerView2, "recyclerView");
        dVar.f340185o = recyclerView2;
        dVar.f340186p = uVar;
        RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        dVar.f340187q = (GridLayoutManager) layoutManager;
        recyclerView2.P(dVar);
        qu1.x xVar = new qu1.x(getContext(), 5);
        this.U = xVar;
        RecyclerView recyclerView3 = this.f92320f;
        EmojiDragStackView indicatorView = this.f92336y;
        t tVar = new t(this);
        kotlin.jvm.internal.o.g(recyclerView3, "recyclerView");
        kotlin.jvm.internal.o.g(indicatorView, "indicatorView");
        xVar.f340227e = recyclerView3;
        xVar.f340228f = tVar;
        recyclerView3.N(xVar);
        recyclerView3.O(xVar);
        recyclerView3.setOnDragListener(xVar);
        indicatorView.setOnTouchListener(new qu1.v(indicatorView));
        kq1.a aVar4 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar4.pe(getController().f199222J, "emoji_manage_finish");
        ((kq1.a) aVar4.ae(getController().f199222J, 8, 28444)).Fd(getController().f199222J, "view_clk", new HashMap());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i17 == -1) {
            if (i16 == 205) {
                Intent intent2 = new Intent();
                intent2.putExtra("CropImageMode", 3);
                intent2.putExtra("CropImage_OutputPath", ru1.m.g());
                ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.o(intent2, 206, this, intent);
                return;
            }
            if (i16 != 206) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.emoji.EmojiCustomUI", "onActivityResult: not found this requestCode", null);
                return;
            }
            if (intent == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.emoji.EmojiCustomUI", "onActivityResult MAT_IMAGE_IN_CROP_ACTIVITY return null.", null);
                return;
            }
            String stringExtra = intent.getStringExtra("CropImage_OutputPath");
            int intExtra = intent.getIntExtra("emoji_type", 0);
            if (stringExtra == null || stringExtra.length() < 1) {
                return;
            }
            String strSubstring = stringExtra.substring(stringExtra.lastIndexOf(47) + 1);
            String str = ru1.m.g() + strSubstring;
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            this.V = r4.f().c().X1(strSubstring);
            a45.c cVar = new a45.c(str);
            cVar.f993b = ho.c.b();
            int iC = ho.c.c();
            cVar.f994c = iC;
            cVar.f995d = iC;
            cVar.a(new w(this, intExtra, strSubstring));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f92319e == p0.EDIT) {
            T6(p0.NORMAL);
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onCreate(bundle);
        this.f92332u = getIntent().getIntExtra("key_emoji_panel_type", this.f92332u);
        this.f92334w = getIntent().getBooleanExtra("key_from_settings_mine", false);
        if (this.f92332u == 1) {
            this.f92333v = jq.k0.f281943q.a(false);
        } else {
            this.f92333v = jq.k0.f281943q.b(false);
        }
        initView();
        T6(p0.NORMAL);
        boolean zBooleanValue = this.f92332u == 1 ? ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_EMOJI_SYNC_CAPTURE_EMOJI_BATCH_DOWNLOAD_BOOLEAN, Boolean.TRUE)).booleanValue() : ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_EMOJI_SYNC_CUSTOM_EMOJI_BATCH_DOWNLOAD_BOOLEAN, Boolean.TRUE)).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiCustomUI", "[cpan] touch batch emoji download from EmojiCustomUI needDownload:%b", Boolean.valueOf(zBooleanValue));
        if (zBooleanValue) {
            new jq.t(this.f92332u, null).a();
        }
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        r4.f().c().add(this.Q);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(406L, 9L, 1L, false);
        g0Var.idkeyStat(406L, 11L, System.currentTimeMillis() - jCurrentTimeMillis, false);
        g0Var.c(12740, 4, "", "", "", 28, 28);
        this.f92333v.f(this.R);
        this.f92333v.b(true);
        bq.v.f17352a.a(true);
        if (this.f92332u == 0) {
            com.tencent.mm.storage.d4 d4Var = com.tencent.mm.storage.d4.f183316j;
            if (d4Var.d() && !com.tencent.mm.storage.l4.f183600d.aa()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiCustomUI", "setupEmojiRecognition: isFromSettingsMine=" + this.f92334w, null);
                if (this.f92334w) {
                    View viewFindViewById = findViewById(R.id.cor);
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "setupEmojiRecognition", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "setupEmojiRecognition", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View viewFindViewById2 = findViewById(R.id.cok);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "setupEmojiRecognition", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "setupEmojiRecognition", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    final MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) findViewById(R.id.coq);
                    mMSwitchBtn.setCheck(d4Var.e());
                    final CustomEmotionRecognitionSwitchStruct customEmotionRecognitionSwitchStruct = new CustomEmotionRecognitionSwitchStruct();
                    customEmotionRecognitionSwitchStruct.f53035d = 1;
                    customEmotionRecognitionSwitchStruct.f53036e = 1L;
                    customEmotionRecognitionSwitchStruct.f53037f = d4Var.e() ? 1L : 2L;
                    customEmotionRecognitionSwitchStruct.k();
                    mMSwitchBtn.setSwitchListener(new y45.u1() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$k
                        @Override // y45.u1
                        public final void onStatusChange(boolean z16) {
                            int i16 = EmojiCustomUI.Y;
                            EmojiCustomUI emojiCustomUI = this.f92348a;
                            emojiCustomUI.getClass();
                            final CustomEmotionRecognitionSwitchStruct customEmotionRecognitionSwitchStruct2 = customEmotionRecognitionSwitchStruct;
                            if (!z16) {
                                customEmotionRecognitionSwitchStruct2.f53036e = 3L;
                                customEmotionRecognitionSwitchStruct2.k();
                                com.tencent.mm.storage.d4.f183316j.h(false);
                            } else {
                                final MMSwitchBtn mMSwitchBtn2 = mMSwitchBtn;
                                mMSwitchBtn2.clearAnimation();
                                mMSwitchBtn2.setCheck(false);
                                w3.a(emojiCustomUI.getContext(), new di5.a() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$n
                                    @Override // di5.a
                                    public final Object invoke() {
                                        int i17 = EmojiCustomUI.Y;
                                        mMSwitchBtn2.setCheck(true);
                                        CustomEmotionRecognitionSwitchStruct customEmotionRecognitionSwitchStruct3 = customEmotionRecognitionSwitchStruct2;
                                        customEmotionRecognitionSwitchStruct3.f53036e = 2L;
                                        customEmotionRecognitionSwitchStruct3.k();
                                        return null;
                                    }
                                }, new di5.a() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$o
                                    @Override // di5.a
                                    public final Object invoke() {
                                        int i17 = EmojiCustomUI.Y;
                                        CustomEmotionRecognitionSwitchStruct customEmotionRecognitionSwitchStruct3 = customEmotionRecognitionSwitchStruct2;
                                        customEmotionRecognitionSwitchStruct3.f53036e = 3L;
                                        customEmotionRecognitionSwitchStruct3.k();
                                        return null;
                                    }
                                });
                            }
                        }
                    });
                } else {
                    final CustomEmotionRecognitionSwitchStruct customEmotionRecognitionSwitchStruct2 = new CustomEmotionRecognitionSwitchStruct();
                    customEmotionRecognitionSwitchStruct2.f53035d = 2;
                    customEmotionRecognitionSwitchStruct2.f53036e = 1L;
                    customEmotionRecognitionSwitchStruct2.f53037f = 2L;
                    customEmotionRecognitionSwitchStruct2.k();
                    if (!rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_EMOTION_RECOGNITION_GUIDE_BOOLEAN_SYNC, false)) {
                        w3.a(this, new di5.a() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$i
                            @Override // di5.a
                            public final Object invoke() {
                                int i16 = EmojiCustomUI.Y;
                                CustomEmotionRecognitionSwitchStruct customEmotionRecognitionSwitchStruct3 = customEmotionRecognitionSwitchStruct2;
                                customEmotionRecognitionSwitchStruct3.f53036e = 2L;
                                customEmotionRecognitionSwitchStruct3.k();
                                return null;
                            }
                        }, new di5.a() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$j
                            @Override // di5.a
                            public final Object invoke() {
                                int i16 = EmojiCustomUI.Y;
                                CustomEmotionRecognitionSwitchStruct customEmotionRecognitionSwitchStruct3 = customEmotionRecognitionSwitchStruct2;
                                customEmotionRecognitionSwitchStruct3.f53036e = 3L;
                                customEmotionRecognitionSwitchStruct3.k();
                                return null;
                            }
                        });
                    }
                }
            }
        }
        du1.g.L();
        setTitleBarDoubleClickListener(new Runnable() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$a
            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView = this.f92338d.f92320f;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(recyclerView, arrayList3.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "lambda$onCreate$0", "()V", "Undefined", "scrollToPosition", "(I)V");
                recyclerView.Z0(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(recyclerView, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "lambda$onCreate$0", "()V", "Undefined", "scrollToPosition", "(I)V");
            }
        });
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.EmojiCustomUI);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        r4.f().c().remove(this.Q);
        this.f92333v.d(this.R);
        this.S.removeCallbacksAndMessages(null);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        rg0.j1.n().f345592b.s(698, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        com.tencent.mm.sdk.platformtools.q3 q3Var;
        super.onResume();
        if (!w4.s(this) && (q3Var = this.S) != null) {
            q3Var.sendEmptyMessageDelayed(1003, 0);
        }
        rg0.j1.n().f345592b.a(698, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiCustomUI", "errType:%d, errCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (!(n1Var instanceof du1.g)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.emoji.EmojiCustomUI", "no emoji operate", null);
            return;
        }
        int i18 = ((du1.g) n1Var).f216074g;
        if (i18 == 2) {
            ProgressDialog progressDialog = this.f92328q;
            if (progressDialog != null && progressDialog.isShowing()) {
                this.f92328q.dismiss();
            }
            if (i16 == 0 && i17 == 0) {
                this.f92321g.C();
                rg0.j1.e().j(new e0(this, new ArrayList(L6(this.f92331t))));
                if (this.f92332u == 0) {
                    bq.t.g().n(true);
                    bq.t.g().l(true);
                } else {
                    bq.t.g().m(true);
                }
                ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
                r4.f().c().J1(L6(this.f92331t), this.f92332u);
                P6();
                R6();
                bq.v.f17352a.a(true);
                if (com.tencent.mm.storage.l4.f183600d.da()) {
                    com.tencent.mm.smiley.b0 b0Var = com.tencent.mm.smiley.b0.f182735a;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiOcrService", "restart", null);
                    b0Var.e(com.tencent.mm.smiley.v.f182915d);
                } else {
                    com.tencent.mm.storage.d4 d4Var = com.tencent.mm.storage.d4.f183316j;
                    if (d4Var.e()) {
                        d4Var.g();
                    }
                }
                addTextOptionMenu(0, getString(R.string.v5), new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$l
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        int i19 = EmojiCustomUI.Y;
                        this.f92351d.T6(p0.NORMAL);
                        return true;
                    }
                });
                this.f92320f.post(new Runnable() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$p
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i19 = EmojiCustomUI.Y;
                        View view = this.f92355d.getController().F(0).f197817j;
                        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
                        aVar.pe(view, "emoji_manage_finish");
                        ((kq1.a) aVar.ae(view, 8, 28444)).Fd(view, "view_clk", new HashMap());
                    }
                });
                N6(false);
                this.f92323i.h();
                this.f92323i.e();
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiCustomUI", "delete failed", null);
                tw4.e1.z(getContext(), getString(R.string.bwq), "", "", getString(R.string.bwr), null, null);
            }
        } else if (i18 == 3 || i18 == 5) {
            ProgressDialog progressDialog2 = this.f92328q;
            if (progressDialog2 != null && progressDialog2.isShowing()) {
                this.f92328q.dismiss();
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.X;
            if (r3Var != null && r3Var.isShowing()) {
                this.X.dismiss();
            }
            if (i16 == 0 && i17 == 0) {
                if (this.f92332u == 0) {
                    bq.t.g().n(true);
                    bq.t.g().l(true);
                } else {
                    bq.t.g().m(true);
                }
                ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
                uu4.l lVarC = r4.f().c();
                int i19 = this.f92332u;
                int i26 = this.F;
                if (i19 == 0) {
                    i26--;
                }
                lVarC.k3(i19, i26, L6(this.f92331t));
                ArrayList arrayList = new ArrayList(this.f92321g.f255292e);
                List listB = this.f92323i.b().b();
                ArrayList arrayList2 = new ArrayList(this.f92331t);
                P6();
                int i27 = this.F;
                if (arrayList2.size() > 0) {
                    dq.u0 u0VarM6 = M6(listB, ((EmojiInfo) arrayList2.get(0)).getMd5());
                    if (u0VarM6 != null) {
                        arrayList.set(i27, u0VarM6);
                        this.f92321g.notifyItemChanged(this.F);
                        i27++;
                    } else {
                        arrayList.remove(this.F);
                        this.f92321g.notifyItemRemoved(this.F);
                    }
                }
                int i28 = i27;
                for (int i29 = 1; i29 < arrayList2.size(); i29++) {
                    dq.u0 u0VarM62 = M6(listB, ((EmojiInfo) arrayList2.get(i29)).getMd5());
                    if (u0VarM62 != null) {
                        arrayList.add(i28, u0VarM62);
                        i28++;
                    }
                }
                this.f92321g.A(arrayList);
                this.f92321g.notifyItemRangeInserted(i27, i28 - i27);
                O6();
                T6(p0.EDIT);
                addTextOptionMenu(0, getString(R.string.v5), new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$q
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        int i36 = EmojiCustomUI.Y;
                        this.f92356d.T6(p0.NORMAL);
                        return true;
                    }
                });
                this.f92320f.post(new Runnable() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiCustomUI$$r
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i36 = EmojiCustomUI.Y;
                        View view = this.f92357d.getController().F(0).f197817j;
                        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
                        aVar.pe(view, "emoji_manage_finish");
                        ((kq1.a) aVar.ae(view, 8, 28444)).Fd(view, "view_clk", new HashMap());
                    }
                });
                R6();
                this.f92320f.post(new c0(this, arrayList2));
            } else {
                ArrayList arrayList3 = new ArrayList(this.f92321g.f255292e);
                arrayList3.remove(this.T);
                this.f92321g.A(arrayList3);
                tw4.e1.z(getContext(), getString(R.string.bwq), "", "", getString(R.string.bwr), null, null);
                this.f92321g.notifyDataSetChanged();
            }
        }
        EmoticonManageDetailStruct emoticonManageDetailStruct = this.G;
        if (i16 == 0 && i17 == 0) {
            emoticonManageDetailStruct.f53292e = 1L;
        } else {
            emoticonManageDetailStruct.f53292e = 2L;
        }
        emoticonManageDetailStruct.k();
    }
}
