package com.tencent.mm.plugin.clean.ui.fileindexui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.CleanService$SelectedItems;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.wcdb.support.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import ko1.a1;
import ko1.k0;
import ko1.m0;
import ko1.u0;
import ko1.v0;
import ko1.w0;
import ko1.x0;
import ko1.z0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lq1.a;
import p55.d;
import qq1.c;
import rd5.t0;
import rg0.a2;
import vl1.x;

@a2
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI;", "Lcom/tencent/mm/ui/vas/VASActivity;", "<init>", "()V", "ko1/k0", "ko1/l0", "ko1/m0", "ko1/s0", "ko1/t0", "app_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes10.dex */
public final class CleanCacheNewUI extends VASActivity {

    /* renamed from: w */
    public static final Integer[][] f90267w = {new Integer[]{0, 2, 3, 16}, new Integer[]{4}, new Integer[]{5}, new Integer[]{6}, new Integer[]{7}, new Integer[]{8}, new Integer[]{9}, new Integer[]{15}, new Integer[]{18}, new Integer[]{17}, new Integer[]{10, 11}, new Integer[]{19}};

    /* renamed from: x */
    public static final Integer[] f90268x = {13, 10, 14, 3, 9, 6, 7, 15, 12, 8, 4, 11};

    /* renamed from: e */
    public k0 f90269e;

    /* renamed from: f */
    public RecyclerView f90270f;

    /* renamed from: g */
    public CancellationSignal f90271g;

    /* renamed from: m */
    public ho1.k0 f90274m;

    /* renamed from: n */
    public String f90275n;

    /* renamed from: o */
    public long f90276o;

    /* renamed from: p */
    public long f90277p;

    /* renamed from: q */
    public long f90278q;

    /* renamed from: s */
    public long f90280s;

    /* renamed from: t */
    public final CleanService$SelectedItems[] f90281t;

    /* renamed from: u */
    public CleanService$SelectedItems[] f90282u;

    /* renamed from: v */
    public final CleanService$SelectedItems f90283v;

    /* renamed from: h */
    public long[] f90272h = new long[21];

    /* renamed from: i */
    public int f90273i = -1;

    /* renamed from: r */
    public String[] f90279r = new String[0];

    public CleanCacheNewUI() {
        CleanService$SelectedItems[] cleanService$SelectedItemsArr = new CleanService$SelectedItems[2];
        for (int i16 = 0; i16 < 2; i16++) {
            cleanService$SelectedItemsArr[i16] = new CleanService$SelectedItems();
        }
        this.f90281t = cleanService$SelectedItemsArr;
        this.f90283v = new CleanService$SelectedItems();
    }

    public static final int L6(CleanCacheNewUI cleanCacheNewUI, int i16) {
        int i17;
        k0 k0Var = cleanCacheNewUI.f90269e;
        Object obj = null;
        if (k0Var == null) {
            o.o("adapter");
            throw null;
        }
        Iterator it = k0Var.f292111d.iterator();
        while (true) {
            i17 = 1;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((m0) next).f292221a == i16) {
                obj = next;
                break;
            }
        }
        m0 m0Var = (m0) obj;
        if (m0Var == null) {
            return 0;
        }
        if (m0Var.f292223c) {
            i17 = 2;
        } else if (m0Var.f292224d <= 0) {
            i17 = 0;
        }
        return i17;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.e0k;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        boolean z16;
        if (i17 == -1) {
            if (i16 == 0 || i16 == 1) {
                if (intent == null) {
                    return;
                }
                CleanService$SelectedItems cleanService$SelectedItems = (CleanService$SelectedItems) intent.getParcelableExtra("select");
                if (cleanService$SelectedItems == null) {
                    cleanService$SelectedItems = new CleanService$SelectedItems();
                }
                long jB = cleanService$SelectedItems.b();
                CleanService$SelectedItems[] cleanService$SelectedItemsArr = this.f90281t;
                if (i16 == 0) {
                    cleanService$SelectedItemsArr[0] = cleanService$SelectedItems;
                    CleanService$SelectedItems[] cleanService$SelectedItemsArr2 = this.f90282u;
                    if (cleanService$SelectedItemsArr2 == null) {
                        o.o("allOriginItems");
                        throw null;
                    }
                    z16 = cleanService$SelectedItemsArr2[0].a() == cleanService$SelectedItems.a();
                    k0 k0Var = this.f90269e;
                    if (k0Var == null) {
                        o.o("adapter");
                        throw null;
                    }
                    k0Var.v(-2, jB, z16);
                } else {
                    cleanService$SelectedItemsArr[1] = cleanService$SelectedItems;
                    CleanService$SelectedItems[] cleanService$SelectedItemsArr3 = this.f90282u;
                    if (cleanService$SelectedItemsArr3 == null) {
                        o.o("allOriginItems");
                        throw null;
                    }
                    z16 = cleanService$SelectedItemsArr3[1].a() == cleanService$SelectedItems.a();
                    k0 k0Var2 = this.f90269e;
                    if (k0Var2 == null) {
                        o.o("adapter");
                        throw null;
                    }
                    k0Var2.v(-1, jB, z16);
                }
            } else if (i16 == 4) {
                if (intent == null) {
                    return;
                }
                boolean booleanExtra = intent.getBooleanExtra("checked", false);
                long longExtra = intent.getLongExtra("checkedSize", 0L);
                String[] stringArrayExtra = intent.getStringArrayExtra("appIds");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                long longExtra2 = intent.getLongExtra("appSize", 0L);
                this.f90279r = stringArrayExtra;
                this.f90280s = longExtra2;
                k0 k0Var3 = this.f90269e;
                if (k0Var3 == null) {
                    o.o("adapter");
                    throw null;
                }
                k0Var3.v(3, longExtra, booleanExtra);
            }
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean z16;
        super.onCreate(bundle);
        setMMTitle(R.string.b8_);
        setBackBtn(new a1(this));
        Intent intent = getIntent();
        this.f90276o = intent.getLongExtra("lastCleaned", 0L);
        int intExtra = intent.getIntExtra("session", -1);
        this.f90273i = intExtra;
        this.f90274m = ho1.k0.f263672p.a(intExtra);
        String stringExtra = intent.getStringExtra("cleanSessionID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f90275n = stringExtra;
        ho1.k0 k0Var = this.f90274m;
        if (k0Var == null) {
            o.o("session");
            throw null;
        }
        synchronized (k0Var) {
            ho1.k0 k0Var2 = this.f90274m;
            if (k0Var2 == null) {
                o.o("session");
                throw null;
            }
            this.f90277p = k0Var2.f263683j;
            if (k0Var2 == null) {
                o.o("session");
                throw null;
            }
            this.f90278q = k0Var2.f263684k;
            if (k0Var2 == null) {
                o.o("session");
                throw null;
            }
            CleanService$SelectedItems[] cleanService$SelectedItemsArr = k0Var2.f263688o;
            z16 = cleanService$SelectedItemsArr == null;
            if (k0Var2 == null) {
                o.o("session");
                throw null;
            }
            if (cleanService$SelectedItemsArr == null) {
                cleanService$SelectedItemsArr = new CleanService$SelectedItems[2];
                for (int i16 = 0; i16 < 2; i16++) {
                    cleanService$SelectedItemsArr[i16] = new CleanService$SelectedItems();
                }
            }
            this.f90282u = cleanService$SelectedItemsArr;
        }
        long[] longArrayExtra = intent.getLongArrayExtra("tagsResult");
        if (longArrayExtra == null) {
            longArrayExtra = ho1.k0.f263672p.a(this.f90273i).f263685l;
        }
        this.f90272h = longArrayExtra;
        int length = longArrayExtra.length;
        a.e(this, c.CacheRemovePage);
        ho1.k0 k0Var3 = this.f90274m;
        if (k0Var3 == null) {
            o.o("session");
            throw null;
        }
        a.f(this, "storage_manage_sessionid", k0Var3.f263675b);
        String str = this.f90275n;
        if (str == null) {
            o.o("cleanSessionID");
            throw null;
        }
        a.f(this, "cache_remove_sessionid", str);
        a.g(this, 4, 32903);
        hideActionbarLine();
        setNavigationbarColor(getColor(R.color.agj));
        LayoutInflater.from(this).inflate(is4.a.D(this) ? R.layout.e0n : R.layout.yq, (ViewGroup) findViewById(R.id.sgw), true);
        this.f90269e = new k0(this);
        View viewFindViewById = findViewById(R.id.bxa);
        o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.f90270f = recyclerView;
        k0 k0Var4 = this.f90269e;
        if (k0Var4 == null) {
            o.o("adapter");
            throw null;
        }
        recyclerView.setAdapter(k0Var4);
        View viewFindViewById2 = findViewById(R.id.mi1);
        o.f(viewFindViewById2, "findViewById(...)");
        Button button = (Button) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.u3d);
        o.f(viewFindViewById3, "findViewById(...)");
        Button button2 = (Button) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.ctb);
        o.f(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.crz);
        o.f(viewFindViewById5, "findViewById(...)");
        Button button3 = (Button) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.dg2);
        o.f(viewFindViewById6, "findViewById(...)");
        k0 k0Var5 = this.f90269e;
        if (k0Var5 == null) {
            o.o("adapter");
            throw null;
        }
        k0Var5.f292113f = new u0(this, textView, button, button2, button3, viewFindViewById6);
        button.setOnClickListener(new v0(this));
        button2.setOnClickListener(new w0(this));
        button3.setVisibility(0);
        button3.setOnClickListener(new x0(this));
        Long[] lArr = new Long[1];
        k0 k0Var6 = this.f90269e;
        if (k0Var6 == null) {
            o.o("adapter");
            throw null;
        }
        lArr[0] = Long.valueOf(k0Var6.w());
        x.q(30, 0L, lArr);
        if (!z16) {
            k0 k0Var7 = this.f90269e;
            if (k0Var7 != null) {
                k0Var7.y();
                return;
            } else {
                o.o("adapter");
                throw null;
            }
        }
        View viewFindViewById7 = findViewById(R.id.iml);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById7, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI", "loadOriginalMediaData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById7.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById7, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI", "loadOriginalMediaData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        RecyclerView recyclerView2 = this.f90270f;
        if (recyclerView2 == null) {
            o.o("listView");
            throw null;
        }
        recyclerView2.setVisibility(8);
        CancellationSignal cancellationSignal = new CancellationSignal();
        ((t0) t0.f344539d).a(new z0(cancellationSignal, this, viewFindViewById7));
        this.f90271g = cancellationSignal;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        CancellationSignal cancellationSignal = this.f90271g;
        if (cancellationSignal != null) {
            cancellationSignal.cancel();
        }
        this.f90271g = null;
        super.onDestroy();
    }
}
