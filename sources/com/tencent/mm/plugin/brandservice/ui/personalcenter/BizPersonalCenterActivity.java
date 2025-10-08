package com.tencent.mm.plugin.brandservice.ui.personalcenter;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.BizPersonalCenterReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.MMActivity;
import gk1.i;
import gk1.j;
import gk1.k;
import gk1.l;
import gk1.n;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.b0;
import ph5.c0;
import wq4.rs;
import wq4.ss;
import yi1.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/brandservice/ui/personalcenter/BizPersonalCenterActivity;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class BizPersonalCenterActivity extends MMActivity {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f88620i = 0;

    /* renamed from: g, reason: collision with root package name */
    public boolean f88623g;

    /* renamed from: e, reason: collision with root package name */
    public final String f88621e = "MicroMsg.BizPersonalCenterActivity";

    /* renamed from: f, reason: collision with root package name */
    public final long f88622f = System.currentTimeMillis() / 1000;

    /* renamed from: h, reason: collision with root package name */
    public final int f88624h = hashCode();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.view.ViewGroup, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r7v7 */
    public final void K6(LinkedList linkedList) {
        int i16;
        LinkedList linkedList2;
        Object obj;
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.f40121am5);
        Iterator it = linkedList.iterator();
        while (true) {
            i16 = 1;
            if (!it.hasNext()) {
                break;
            }
            rs rsVar = (rs) it.next();
            LinkedList cell_list = rsVar.f409247d;
            o.f(cell_list, "cell_list");
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : cell_list) {
                int i17 = ((ss) obj2).f410138d;
                j[] jVarArr = j.f247866d;
                if (i17 == 1 || i17 == 2 || i17 == 3) {
                    arrayList.add(obj2);
                }
            }
            rsVar.f409247d = new LinkedList(arrayList);
        }
        String str = z.f182616a;
        boolean z16 = this.f88623g;
        String str2 = this.f88621e;
        Object obj3 = null;
        if (z16) {
            linkedList2 = linkedList;
        } else {
            Iterator it5 = linkedList.iterator();
            boolean z17 = false;
            boolean z18 = false;
            boolean z19 = false;
            while (it5.hasNext()) {
                LinkedList cell_list2 = ((rs) it5.next()).f409247d;
                o.f(cell_list2, "cell_list");
                Iterator it6 = cell_list2.iterator();
                while (it6.hasNext()) {
                    int i18 = ((ss) it6.next()).f410139e;
                    i[] iVarArr = i.f247865d;
                    if (i18 == 1) {
                        z17 = true;
                    } else if (i18 == 6) {
                        z18 = true;
                    } else if (i18 == 7) {
                        z19 = true;
                    }
                }
            }
            m2.j(str2, "myMessageOk = " + z17 + ", notificationOk = " + z18 + ", settingOk = " + z19, null);
            if ((z17 && z18 && z19) ? false : true) {
                BizPersonalCenterReportStruct bizPersonalCenterReportStruct = new BizPersonalCenterReportStruct();
                bizPersonalCenterReportStruct.f52705d = 102L;
                bizPersonalCenterReportStruct.k();
                m2.s(str2, "triggerRedLine!", null);
                rs rsVar2 = new rs();
                LinkedList linkedList3 = rsVar2.f409247d;
                ss ssVar = new ss();
                i[] iVarArr2 = i.f247865d;
                ssVar.f410139e = 1;
                ssVar.f410143i = getContext().getResources().getString(R.string.alp);
                j[] jVarArr2 = j.f247866d;
                ssVar.f410138d = 1;
                linkedList3.add(ssVar);
                rs rsVar3 = new rs();
                LinkedList linkedList4 = rsVar3.f409247d;
                ss ssVar2 = new ss();
                ssVar2.f410139e = 6;
                ssVar2.f410143i = getContext().getResources().getString(R.string.alr);
                ssVar2.f410138d = 1;
                linkedList4.add(ssVar2);
                LinkedList linkedList5 = rsVar3.f409247d;
                ss ssVar3 = new ss();
                ssVar3.f410139e = 7;
                ssVar3.f410143i = getContext().getResources().getString(R.string.alt);
                ssVar3.f410138d = 1;
                linkedList5.add(ssVar3);
                linkedList2 = new LinkedList();
                linkedList2.add(rsVar2);
                linkedList2.add(rsVar3);
            } else {
                BizPersonalCenterReportStruct bizPersonalCenterReportStruct2 = new BizPersonalCenterReportStruct();
                bizPersonalCenterReportStruct2.f52705d = 101L;
                bizPersonalCenterReportStruct2.k();
                linkedList2 = linkedList;
            }
        }
        int size = linkedList2.size();
        int i19 = 0;
        while (i19 < size) {
            Object obj4 = linkedList2.get(i19);
            o.f(obj4, "get(...)");
            rs rsVar4 = (rs) obj4;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMarginStart(a.b(this, 12));
            layoutParams.setMarginEnd(a.b(this, 12));
            if (i19 > 0) {
                layoutParams.topMargin = a.b(this, 12);
            }
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(i16);
            linearLayout2.setLayoutParams(layoutParams);
            e.h(e.f437041a, linearLayout2, a.b(this, 8), false, false, 12, null);
            if (rsVar4.f409247d.size() > 0) {
                LinkedList cell_list3 = rsVar4.f409247d;
                o.f(cell_list3, "cell_list");
                int i26 = 0;
                ?? r76 = obj3;
                for (Object obj5 : cell_list3) {
                    int i27 = i26 + 1;
                    if (i26 < 0) {
                        c0.p();
                        throw null;
                    }
                    ss ssVar4 = (ss) obj5;
                    m2.j(str2, "createTable, cellName = " + ssVar4.f410139e + ", cellType = " + ssVar4.f410138d + ", content = " + ssVar4.f410143i + ", url = " + ssVar4.f410140f, r76);
                    int size2 = rsVar4.f409247d.size();
                    View viewInflate = LayoutInflater.from(this).inflate(R.layout.f44325ky, (ViewGroup) r76);
                    ((TextView) viewInflate.findViewById(R.id.f40120am4)).setText(ssVar4.f410143i);
                    View viewFindViewById = viewInflate.findViewById(R.id.f40119am3);
                    if (i26 == size2 - 1) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal = c.f279565a;
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/brandservice/ui/personalcenter/BizPersonalCenterActivity", "createTableItem", "(Lcom/tencent/mm/protocal/protobuf/CellInfo;II)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/brandservice/ui/personalcenter/BizPersonalCenterActivity", "createTableItem", "(Lcom/tencent/mm/protocal/protobuf/CellInfo;II)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal2 = c.f279565a;
                        arrayList3.add(0);
                        Collections.reverse(arrayList3);
                        ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/brandservice/ui/personalcenter/BizPersonalCenterActivity", "createTableItem", "(Lcom/tencent/mm/protocal/protobuf/CellInfo;II)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/brandservice/ui/personalcenter/BizPersonalCenterActivity", "createTableItem", "(Lcom/tencent/mm/protocal/protobuf/CellInfo;II)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    viewInflate.setOnClickListener(new k(ssVar4, this));
                    linearLayout2.addView(viewInflate);
                    i26 = i27;
                    r76 = 0;
                }
                obj = r76;
                linearLayout.addView(linearLayout2);
            } else {
                obj = obj3;
            }
            i19++;
            obj3 = obj;
            i16 = 1;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44326kz;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (this.f88624h == i16 && -1 == i17 && intent != null) {
            setResult(-1, intent);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m2.j(this.f88621e, "onCreate", null);
        setMMTitle("");
        setBackBtn(new l(this));
        boolean booleanExtra = getIntent().getBooleanExtra("biz_is_brand", false);
        this.f88623g = booleanExtra;
        if (!booleanExtra) {
            LinkedList dynamic_list = n.f247871a.c().f397390f;
            o.f(dynamic_list, "dynamic_list");
            K6(dynamic_list);
            BizPersonalCenterReportStruct bizPersonalCenterReportStruct = new BizPersonalCenterReportStruct();
            bizPersonalCenterReportStruct.f52705d = 1L;
            bizPersonalCenterReportStruct.f52706e = 0L;
            bizPersonalCenterReportStruct.f52707f = bizPersonalCenterReportStruct.f52712k;
            bizPersonalCenterReportStruct.k();
            return;
        }
        rs rsVar = new rs();
        ss ssVar = new ss();
        j[] jVarArr = j.f247866d;
        ssVar.f410138d = 1;
        ssVar.f410143i = getString(R.string.mdf);
        i[] iVarArr = i.f247865d;
        ssVar.f410139e = 9;
        ss ssVar2 = new ss();
        ssVar2.f410138d = 1;
        ssVar2.f410143i = getString(R.string.alr);
        i[] iVarArr2 = i.f247865d;
        ssVar2.f410139e = 10;
        ss ssVar3 = new ss();
        ssVar3.f410138d = 1;
        ssVar3.f410143i = getString(R.string.alt);
        i[] iVarArr3 = i.f247865d;
        ssVar3.f410139e = 11;
        rsVar.f409247d = new LinkedList(c0.i(ssVar, ssVar2, ssVar3));
        K6(new LinkedList(b0.c(rsVar)));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        BizPersonalCenterReportStruct bizPersonalCenterReportStruct = new BizPersonalCenterReportStruct();
        bizPersonalCenterReportStruct.f52705d = 2L;
        bizPersonalCenterReportStruct.f52706e = 0L;
        bizPersonalCenterReportStruct.f52707f = bizPersonalCenterReportStruct.f52712k;
        bizPersonalCenterReportStruct.k();
    }
}
