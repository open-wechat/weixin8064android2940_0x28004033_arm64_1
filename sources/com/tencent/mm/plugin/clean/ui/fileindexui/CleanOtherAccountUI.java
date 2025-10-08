package com.tencent.mm.plugin.clean.ui.fileindexui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.app.p7;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import com.tencent.wcdb.support.CancellationSignal;
import com.tencent.xweb.WebView;
import ho1.k0;
import ho1.l0;
import hp3.g;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import ko1.d6;
import ko1.h6;
import ko1.i6;
import ko1.m6;
import ko1.x5;
import kotlin.Metadata;
import p55.d;
import rg0.a2;

@a2
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI;", "Lcom/tencent/mm/ui/vas/VASActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes.dex */
public final class CleanOtherAccountUI extends VASActivity {

    /* renamed from: e, reason: collision with root package name */
    public boolean f90397e;

    /* renamed from: f, reason: collision with root package name */
    public CancellationSignal f90398f;

    /* renamed from: g, reason: collision with root package name */
    public i1 f90399g;

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        if (!this.f90397e) {
            super.finish();
            return;
        }
        ((p7) g.b()).d(new Intent().putExtra("Intro_Need_Clear_Top ", true), getContext());
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dmc;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f90397e = false;
        boolean booleanExtra = getIntent().getBooleanExtra("cleanModuleFiles", false);
        boolean z16 = booleanExtra && WebView.f204181q;
        k0 k0VarA = k0.f263672p.a(getIntent().getIntExtra("session", -1));
        long j16 = k0VarA.f263679f;
        int i16 = k0VarA.f263680g;
        long j17 = j16 + (booleanExtra ? k0VarA.f263681h : 0L);
        int i17 = i16 + (booleanExtra ? k0VarA.f263682i : 0);
        setBackBtn(new x5(this));
        setMMTitle("");
        setActionbarColor(getColor(R.color.aaw));
        hideActionbarLine();
        View viewFindViewById = findViewById(R.id.r0z);
        View viewFindViewById2 = findViewById(R.id.qzg);
        View viewFindViewById3 = findViewById(R.id.l68);
        TextView textView = (TextView) findViewById(R.id.qze);
        TextView textView2 = (TextView) findViewById(R.id.qzf);
        TextView textView3 = (TextView) findViewById(R.id.mbo);
        TextView textView4 = (TextView) findViewById(R.id.m9e);
        TextView textView5 = (TextView) findViewById(R.id.d2_);
        TextView textView6 = (TextView) findViewById(R.id.s1x);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI", "initUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(viewFindViewById, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI", "initUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI", "initUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(viewFindViewById2, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI", "initUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI", "initUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        a.f(viewFindViewById3, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI", "initUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        String strB = l0.b(j17);
        textView4.setText(getString(R.string.dxx, strB));
        oj.p0(((TextView) findViewById(R.id.o3c)).getPaint());
        oj.p0(textView.getPaint());
        oj.p0(textView3.getPaint());
        int i18 = (((i17 / 5) + CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL) - 1) / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        ((TextView) findViewById(R.id.o7z)).setText(getString(R.string.f46883ey2, Integer.valueOf(i18)));
        View viewFindViewById4 = findViewById(R.id.s8_);
        int i19 = z16 ? 0 : 8;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Integer.valueOf(i19));
        Collections.reverse(arrayList4);
        a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI", "initUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        a.f(viewFindViewById4, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI", "initUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m6 m6Var = new m6(this, booleanExtra, k0VarA, j17, viewFindViewById, viewFindViewById2, viewFindViewById3, textView3, textView4, z16, textView5, textView6, i17, textView, textView2);
        View viewFindViewById5 = findViewById(R.id.b5i);
        TextView textView7 = (TextView) findViewById(R.id.jbv);
        textView7.setText(getString(R.string.dxp, strB));
        textView7.setOnClickListener(new d6(this, viewFindViewById, viewFindViewById2, viewFindViewById3, textView, textView2, i18, viewFindViewById5, m6Var));
        viewFindViewById5.setOnClickListener(new h6(this, textView, textView2, viewFindViewById5));
        textView5.setOnClickListener(new i6(this));
    }
}
