package com.tencent.mm.plugin.welab.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import dl4.q;
import dl4.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jc3.i;
import je0.c;
import jl4.a;
import kl4.j;
import kl4.k;
import kl4.l;
import kl4.m;
import ll4.h;
import rg0.a2;

@a2
/* loaded from: classes9.dex */
public class WelabMainUI extends MMActivity {

    /* renamed from: r */
    public static final Map f177904r = new j();

    /* renamed from: f */
    public LinearLayout f177906f;

    /* renamed from: g */
    public LinearLayout f177907g;

    /* renamed from: h */
    public LinearLayout f177908h;

    /* renamed from: i */
    public LinearLayout f177909i;

    /* renamed from: m */
    public View f177910m;

    /* renamed from: n */
    public View f177911n;

    /* renamed from: o */
    public List f177912o;

    /* renamed from: e */
    public boolean f177905e = false;

    /* renamed from: p */
    public final Comparator f177913p = new k(this);

    /* renamed from: q */
    public final View.OnClickListener f177914q = new l(this);

    public final void K6(a aVar, LinearLayout linearLayout) throws NoSuchFieldException, Resources.NotFoundException {
        LinearLayout linearLayout2 = (LinearLayout) getLayoutInflater().inflate(R.layout.d_9, (ViewGroup) linearLayout, false);
        ImageView imageView = (ImageView) linearLayout2.findViewById(R.id.od0);
        ImageView imageView2 = (ImageView) linearLayout2.findViewById(R.id.a19);
        TextView textView = (TextView) linearLayout2.findViewById(R.id.obc);
        TextView textView2 = (TextView) linearLayout2.findViewById(R.id.ns9);
        TextView textView3 = (TextView) linearLayout2.findViewById(R.id.oq7);
        if (h.f298711c.a(aVar)) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
            i.ga().k(new m(imageView, textView3, aVar, linearLayout2));
        }
        vu0.a aVarB = vu0.a.b();
        String strD0 = aVar.D0("field_ThumbUrl");
        q qVar = q.f214902c;
        aVarB.h(strD0, imageView2, qVar.f214904b);
        textView.setText(qVar.a(aVar));
        textView2.setText(aVar.D0("field_Desc"));
        linearLayout2.setTag(aVar);
        linearLayout2.setOnClickListener(this.f177914q);
        linearLayout.addView(linearLayout2);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d_a;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.l_a);
        setTitleDividerColor(R.color.aaw);
        setActionbarColor(getResources().getColor(R.color.aav));
        setActionbarElementColor(getResources().getColor(R.color.an));
        this.f177906f = (LinearLayout) findViewById(R.id.ki9);
        this.f177908h = (LinearLayout) findViewById(R.id.ki_);
        this.f177907g = (LinearLayout) findViewById(R.id.njd);
        this.f177909i = (LinearLayout) findViewById(R.id.nje);
        this.f177910m = findViewById(R.id.l5f);
        this.f177911n = findViewById(R.id.kbt);
        this.f177910m.setOnClickListener(new kl4.h(this));
        setBackBtn(new kl4.i(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setIsDarkActionbarBg(true);
        hideActionbarLine();
        if (getIntent() != null) {
            this.f177905e = getIntent().getIntExtra("para_from_with_red_point", 0) == 1;
            this.f177912o = getIntent().getStringArrayListExtra("key_exclude_apps");
        }
        initView();
        h hVar = h.f298711c;
        hVar.getClass();
        a3.d().edit().putBoolean("key_has_enter_welab", true).commit();
        hVar.d();
        y.b("", 1, this.f177905e);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws NoSuchFieldException, Resources.NotFoundException {
        super.onResume();
        this.f177908h.removeAllViews();
        this.f177909i.removeAllViews();
        List listD = q.f214902c.d();
        ArrayList arrayList = (ArrayList) listD;
        boolean zIsEmpty = arrayList.isEmpty();
        Comparator comparator = this.f177913p;
        if (zIsEmpty) {
            this.f177906f.setVisibility(8);
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                if (!x8.K0(aVar.field_LabsAppId) && this.f177912o.contains(aVar.field_LabsAppId)) {
                    it.remove();
                }
            }
            if (arrayList.isEmpty()) {
                this.f177906f.setVisibility(8);
            } else {
                this.f177906f.setVisibility(0);
                Collections.sort(listD, comparator);
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    K6((a) it5.next(), this.f177908h);
                }
                this.f177908h.getChildCount();
            }
        }
        List listX0 = q.f214902c.c().x0();
        ArrayList arrayList2 = (ArrayList) listX0;
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            a aVar2 = (a) it6.next();
            long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - aVar2.field_endtime;
            q qVar = q.f214902c;
            if (jCurrentTimeMillis >= 2592000 || "labs1de6f3".equals(aVar2.field_LabsAppId)) {
                it6.remove();
                qVar.c().delete(aVar2, new String[0]);
            } else if (aVar2.F0() && aVar2.field_Switch != 3) {
                aVar2.field_Switch = 3;
                qVar.c().update(aVar2, new String[0]);
            } else if (aVar2.field_Switch != 3) {
                it6.remove();
            }
        }
        m2.j("WelabMgr", "stopped lab %s", listX0.toString());
        if (arrayList2.isEmpty()) {
            this.f177907g.setVisibility(8);
        } else {
            this.f177907g.setVisibility(0);
            Collections.sort(listX0, comparator);
            Iterator it7 = arrayList2.iterator();
            while (it7.hasNext()) {
                K6((a) it7.next(), this.f177909i);
            }
            this.f177909i.getChildCount();
        }
        if (this.f177906f.getVisibility() == 0 || this.f177907g.getVisibility() == 0) {
            View view = this.f177911n;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/welab/ui/WelabMainUI", "setNoAppView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/welab/ui/WelabMainUI", "setNoAppView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f177911n;
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/welab/ui/WelabMainUI", "setNoAppView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/welab/ui/WelabMainUI", "setNoAppView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
