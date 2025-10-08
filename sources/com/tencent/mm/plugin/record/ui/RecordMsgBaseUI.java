package com.tencent.mm.plugin.record.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FavUIPhotoInfoEvent;
import com.tencent.mm.autogen.events.UIStatusChangedEvent;
import com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import dl.aa;
import dl.jz;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class RecordMsgBaseUI extends BaseFavDetailReportUI {

    /* renamed from: o */
    public g0 f146048o;

    /* renamed from: s */
    public View f146052s;

    /* renamed from: n */
    public ListView f146047n = null;

    /* renamed from: p */
    public long f146049p = -1;

    /* renamed from: q */
    public String f146050q = "";

    /* renamed from: r */
    public String f146051r = "";

    /* renamed from: t */
    public final IListener f146053t = new IListener<FavUIPhotoInfoEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.record.ui.RecordMsgBaseUI.1
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1051078375;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            FavUIPhotoInfoEvent favUIPhotoInfoEvent = (FavUIPhotoInfoEvent) iEvent;
            RecordMsgBaseUI recordMsgBaseUI = RecordMsgBaseUI.this;
            int firstVisiblePosition = recordMsgBaseUI.f146047n.getFirstVisiblePosition();
            int lastVisiblePosition = recordMsgBaseUI.f146047n.getLastVisiblePosition();
            int iMax = Math.max(firstVisiblePosition, 0);
            int iMax2 = Math.max(lastVisiblePosition, 0);
            if (iMax < 0 || iMax2 >= recordMsgBaseUI.f146047n.getAdapter().getCount()) {
                m2.j("MicroMsg.RecordMsgBaseUI", "invalid position %d-%d, cnt:%d", Integer.valueOf(iMax), Integer.valueOf(iMax2), Integer.valueOf(recordMsgBaseUI.f146047n.getAdapter().getCount()));
                return false;
            }
            while (iMax <= iMax2) {
                zk0 zk0Var = (zk0) recordMsgBaseUI.f146047n.getAdapter().getItem(iMax);
                if (zk0Var != null && x8.D0(zk0Var.T, favUIPhotoInfoEvent.f51589g.f214726a)) {
                    View childAt = recordMsgBaseUI.f146047n.getChildAt(iMax);
                    if (childAt == null) {
                        m2.e("MicroMsg.RecordMsgBaseUI", "[getPhotoInfo] getChildAt(%d)", Integer.valueOf(iMax));
                    } else {
                        View viewFindViewById = childAt.findViewById(R.id.lp8);
                        if (viewFindViewById != null) {
                            int[] iArr = new int[2];
                            viewFindViewById.getLocationInWindow(iArr);
                            int i16 = iArr[0];
                            aa aaVar = favUIPhotoInfoEvent.f51590h;
                            aaVar.f212292a = i16;
                            aaVar.f212293b = iArr[1];
                            aaVar.f212294c = viewFindViewById.getWidth();
                            aaVar.f212295d = viewFindViewById.getHeight();
                        }
                    }
                }
                iMax++;
            }
            return true;
        }
    };

    /* renamed from: u */
    public View f146054u = null;

    /* renamed from: v */
    public View f146055v = null;

    /* renamed from: com.tencent.mm.plugin.record.ui.RecordMsgBaseUI$1 */
    public class AnonymousClass1 extends IListener<FavUIPhotoInfoEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1051078375;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            FavUIPhotoInfoEvent favUIPhotoInfoEvent = (FavUIPhotoInfoEvent) iEvent;
            RecordMsgBaseUI recordMsgBaseUI = RecordMsgBaseUI.this;
            int firstVisiblePosition = recordMsgBaseUI.f146047n.getFirstVisiblePosition();
            int lastVisiblePosition = recordMsgBaseUI.f146047n.getLastVisiblePosition();
            int iMax = Math.max(firstVisiblePosition, 0);
            int iMax2 = Math.max(lastVisiblePosition, 0);
            if (iMax < 0 || iMax2 >= recordMsgBaseUI.f146047n.getAdapter().getCount()) {
                m2.j("MicroMsg.RecordMsgBaseUI", "invalid position %d-%d, cnt:%d", Integer.valueOf(iMax), Integer.valueOf(iMax2), Integer.valueOf(recordMsgBaseUI.f146047n.getAdapter().getCount()));
                return false;
            }
            while (iMax <= iMax2) {
                zk0 zk0Var = (zk0) recordMsgBaseUI.f146047n.getAdapter().getItem(iMax);
                if (zk0Var != null && x8.D0(zk0Var.T, favUIPhotoInfoEvent.f51589g.f214726a)) {
                    View childAt = recordMsgBaseUI.f146047n.getChildAt(iMax);
                    if (childAt == null) {
                        m2.e("MicroMsg.RecordMsgBaseUI", "[getPhotoInfo] getChildAt(%d)", Integer.valueOf(iMax));
                    } else {
                        View viewFindViewById = childAt.findViewById(R.id.lp8);
                        if (viewFindViewById != null) {
                            int[] iArr = new int[2];
                            viewFindViewById.getLocationInWindow(iArr);
                            int i16 = iArr[0];
                            aa aaVar = favUIPhotoInfoEvent.f51590h;
                            aaVar.f212292a = i16;
                            aaVar.f212293b = iArr[1];
                            aaVar.f212294c = viewFindViewById.getWidth();
                            aaVar.f212295d = viewFindViewById.getHeight();
                        }
                    }
                }
                iMax++;
            }
            return true;
        }
    }

    public final String O6(String str) {
        try {
            return (String) DateFormat.format(getContext().getString(R.string.fcl), new SimpleDateFormat("yyyy-MM-dd").parse(str).getTime());
        } catch (ParseException unused) {
            return str;
        }
    }

    public abstract g0 P6();

    public abstract String Q6();

    public abstract String R6();

    public abstract String S6();

    public void T6() {
        String str;
        String str2;
        rn0.q qVarU;
        String str3;
        this.f146048o = P6();
        this.f146049p = getIntent().getLongExtra("message_id", -1L);
        this.f146050q = getIntent().getStringExtra("record_app_id");
        this.f146051r = getIntent().getStringExtra("message_talker");
        this.f146047n = (ListView) findViewById(R.id.lpg);
        V6();
        String strR6 = R6();
        String strQ6 = Q6();
        com.tencent.mm.pluginsdk.model.app.m mVarG = null;
        if (x8.K0(strR6) || x8.K0(strQ6)) {
            m2.j("MicroMsg.RecordMsgBaseUI", "subtitle time error!", null);
        } else {
            String str4 = strR6.split(" ")[0];
            String str5 = strQ6.split(" ")[0];
            if (!strR6.split("-")[0].equals(strQ6.split("-")[0])) {
                this.f146048o.f146174i = true;
            } else if (str4.equals(str5)) {
                this.f146048o.f146175m = false;
            } else {
                this.f146048o.f146175m = true;
            }
        }
        if (this.f146054u == null) {
            View viewInflate = View.inflate(getContext(), R.layout.cd6, null);
            this.f146054u = viewInflate;
            this.f146047n.addHeaderView(viewInflate, null, false);
        }
        TextView textView = (TextView) this.f146054u.findViewById(R.id.odd);
        String strR62 = R6();
        String strQ62 = Q6();
        if (x8.K0(strR62) || x8.K0(strQ62)) {
            m2.j("MicroMsg.RecordMsgBaseUI", "subtitle time error!", null);
        } else {
            String strO6 = O6(strR62.split(" ")[0]);
            String strO62 = O6(strQ62.split(" ")[0]);
            if (!strO6.equals(strO62)) {
                strO6 = strO6 + " " + getString(R.string.jyc) + " " + strO62;
            }
            textView.setText(strO6);
        }
        if (this.f146055v == null) {
            View viewInflate2 = View.inflate(getContext(), R.layout.cd5, null);
            this.f146055v = viewInflate2;
            this.f146047n.addFooterView(viewInflate2, null, false);
        }
        View view = this.f146055v;
        if (x8.K0(this.f146050q)) {
            i8 i8VarCh = sn0.g0.ch(this.f146051r, this.f146049p);
            if (i8VarCh == null || (qVarU = rn0.q.u(i8VarCh.X1())) == null) {
                str = null;
            } else {
                this.f146050q = qVarU.f347415d;
                ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
                String str6 = this.f146050q;
                int i16 = qVarU.F;
                ((cs.c) i0Var).getClass();
                mVarG = com.tencent.mm.pluginsdk.model.app.w.h(str6, i16);
                str = (mVarG == null || (str3 = mVarG.field_appName) == null || str3.trim().length() <= 0) ? qVarU.G : mVarG.field_appName;
            }
        } else {
            ds.i0 i0Var2 = (ds.i0) bv4.n0.c(ds.i0.class);
            String str7 = this.f146050q;
            ((cs.c) i0Var2).getClass();
            mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str7);
            str = (mVarG == null || (str2 = mVarG.field_appName) == null || str2.trim().length() <= 0) ? "" : mVarG.field_appName;
        }
        if (!x8.K0(this.f146050q) && mVarG != null) {
            View viewFindViewById = view.findViewById(R.id.kjr);
            this.f146052s = viewFindViewById;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/record/ui/RecordMsgBaseUI", "showSourceLayoutIfNeed", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/record/ui/RecordMsgBaseUI", "showSourceLayoutIfNeed", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ImageView imageView = (ImageView) view.findViewById(R.id.a49);
            TextView textView2 = (TextView) view.findViewById(R.id.a4_);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            int textSize = (int) (textView2.getTextSize() * 1.5d);
            layoutParams.height = textSize;
            layoutParams.width = textSize;
            imageView.setLayoutParams(layoutParams);
            textView2.setText(getResources().getString(R.string.hfo, ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ba(getContext(), mVarG, str)));
            Bitmap bitmapGa = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).ga(this.f146050q, 1, is4.a.g(getContext()));
            if (bitmapGa == null || bitmapGa.isRecycled()) {
                Resources resources = getResources();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(R.drawable.bku));
                arrayList2.add(resources);
                Object obj = new Object();
                Collections.reverse(arrayList2);
                ie0.a.d(obj, arrayList2.toArray(), "com/tencent/mm/plugin/record/ui/RecordMsgBaseUI", "initWatermarkIcon", "(Landroid/widget/ImageView;Ljava/lang/String;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue());
                ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/record/ui/RecordMsgBaseUI", "initWatermarkIcon", "(Landroid/widget/ImageView;Ljava/lang/String;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
                BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapDecodeResource);
                int dimension = (int) getResources().getDimension(R.dimen.ja);
                bitmapDrawable.setBounds(0, 0, dimension, dimension);
                imageView.setImageDrawable(bitmapDrawable);
            } else {
                BitmapDrawable bitmapDrawable2 = new BitmapDrawable(bitmapGa);
                int dimension2 = (int) getResources().getDimension(R.dimen.ja);
                bitmapDrawable2.setBounds(0, 0, dimension2, dimension2);
                imageView.setImageDrawable(bitmapDrawable2);
            }
        }
        this.f146047n.setAdapter((ListAdapter) this.f146048o);
        g0 g0Var = this.f146048o;
        g0Var.f146177o = this.f146047n;
        int i17 = this.f95016h.f387307a;
        SparseArray sparseArray = g0Var.f146173h;
        sparseArray.put(0, new com.tencent.mm.plugin.record.ui.viewWrappers.z(g0Var.f146171f));
        com.tencent.mm.plugin.record.ui.viewWrappers.m mVar = new com.tencent.mm.plugin.record.ui.viewWrappers.m(g0Var.f146180r, g0Var.f146177o);
        mVar.f146324g = g0Var.f146169d;
        sparseArray.put(1, g0Var.j(mVar));
        sparseArray.put(2, new com.tencent.mm.plugin.record.ui.viewWrappers.a0());
        com.tencent.mm.plugin.record.ui.viewWrappers.n nVar = new com.tencent.mm.plugin.record.ui.viewWrappers.n(g0Var.f146180r, g0Var.f146172g);
        nVar.f146333e = g0Var.f146183u;
        nVar.f146334f = g0Var.f146184v;
        nVar.f146335g = g0Var.f146169d;
        nVar.f146336h = g0Var.f146170e;
        nVar.f146337i = g0Var.c();
        sparseArray.put(3, nVar);
        sparseArray.put(4, new com.tencent.mm.plugin.record.ui.viewWrappers.t(g0Var.f146180r));
        sparseArray.put(5, new com.tencent.mm.plugin.record.ui.viewWrappers.a());
        this.f146048o.f146182t = getIntent().getIntExtra("preChatTYPE", 0);
        this.f146047n.setOnScrollListener(new h0(this));
        setBackBtn(new i0(this));
        W6();
        this.f146047n.postDelayed(new j0(this), 100L);
    }

    public abstract void U6(int i16, int i17, Intent intent);

    public void V6() {
        String strS6 = S6();
        String string = getContext().getString(R.string.c63);
        if (strS6 != null && strS6.endsWith(string) && strS6.lastIndexOf(string) >= 1) {
            strS6 = strS6.substring(0, strS6.lastIndexOf(string) - 1);
        }
        setMMTitle(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(getContext(), strS6, getResources().getDimensionPixelSize(R.dimen.k)));
    }

    public abstract void W6();

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cd8;
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavSearchReportUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        U6(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavSearchReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        qo4.l1.f(this);
        super.onCreate(bundle);
        T6();
        this.f146053t.alive();
        qo4.l1.c(this);
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f146053t.dead();
        g0 g0Var = this.f146048o;
        if (g0Var != null) {
            g0Var.a();
        }
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        g0 g0Var = this.f146048o;
        if (g0Var != null) {
            int i16 = 0;
            while (true) {
                SparseArray sparseArray = g0Var.f146173h;
                if (i16 >= sparseArray.size()) {
                    break;
                }
                f0 f0Var = (f0) sparseArray.valueAt(i16);
                if (f0Var != null) {
                    f0Var.pause();
                }
                i16++;
            }
        }
        UIStatusChangedEvent uIStatusChangedEvent = new UIStatusChangedEvent();
        uIStatusChangedEvent.f52246g.f213363a = 1;
        uIStatusChangedEvent.e();
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        UIStatusChangedEvent uIStatusChangedEvent = new UIStatusChangedEvent();
        ListView listView = this.f146047n;
        if (listView != null) {
            jz jzVar = uIStatusChangedEvent.f52246g;
            jzVar.f213363a = 0;
            jzVar.f213364b = listView.getFirstVisiblePosition();
            jzVar.f213365c = this.f146047n.getLastVisiblePosition();
            jzVar.f213366d = this.f146047n.getHeaderViewsCount();
            uIStatusChangedEvent.e();
        }
    }
}
