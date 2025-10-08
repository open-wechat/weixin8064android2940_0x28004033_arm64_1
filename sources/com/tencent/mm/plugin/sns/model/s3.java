package com.tencent.mm.plugin.sns.model;

import android.content.SharedPreferences;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PInt;
import java.util.concurrent.ExecutorService;

/* loaded from: classes4.dex */
public class s3 extends com.tencent.mm.pluginsdk.model.x2 {

    /* renamed from: c */
    public final SharedPreferences f154905c;

    /* renamed from: d */
    public final String f154906d;

    /* renamed from: e */
    public final String f154907e;

    /* renamed from: f */
    public final PInt f154908f = new PInt();

    /* renamed from: g */
    public final PInt f154909g = new PInt();

    /* renamed from: h */
    public final String f154910h;

    /* renamed from: i */
    public final String f154911i;

    /* renamed from: j */
    public final /* synthetic */ t3 f154912j;

    public s3(t3 t3Var) {
        this.f154912j = t3Var;
        this.f154905c = null;
        this.f154906d = "";
        this.f154907e = "";
        this.f154905c = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("preferences_remove_task", 0);
        rg0.j1.i();
        if (rg0.j1.b().m()) {
            String strS = nt0.w1.s();
            this.f154911i = strS;
            this.f154906d = "remove_key_base" + strS;
            this.f154907e = "remove_key" + strS;
            rg0.j1.i();
            if (!rg0.j1.b().m() || l4.Fd() || l4.Fa() == null || l4.hc() == null) {
                return;
            }
            this.f154910h = l4.hc().R0(strS).field_bgId;
            boolean z16 = t3.f154925e;
            SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
            t3Var.f154927a = true;
            SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
        }
    }

    @Override // com.tencent.mm.pluginsdk.model.x2
    public Object a(Object[] objArr) {
        Boolean bool;
        StringBuilder sb6;
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.model.RemoveSnsTask$simpleClean");
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.model.RemoveSnsTask$simpleClean");
        if (t3.f154925e) {
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
            boolean z16 = this.f154912j.f154927a;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
            if (!z16) {
                bool = Boolean.FALSE;
                SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.model.RemoveSnsTask$simpleClean");
            } else if (l4.Fd()) {
                t3.f154925e = false;
                bool = Boolean.FALSE;
                SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.model.RemoveSnsTask$simpleClean");
            } else {
                String str = this.f154906d;
                SharedPreferences sharedPreferences = this.f154905c;
                int i16 = sharedPreferences.getInt(str, 0);
                PInt pInt = this.f154908f;
                pInt.value = i16;
                int i17 = sharedPreferences.getInt(this.f154907e, 0);
                PInt pInt2 = this.f154909g;
                pInt2.value = i17;
                String strGa = l4.ga();
                try {
                    System.currentTimeMillis();
                    sb6 = new StringBuilder();
                    sb6.append(strGa);
                    char[] cArr = t3.f154926f;
                    sb6.append(cArr[pInt.value % 36]);
                    sb6.append("/");
                    sb6.append(cArr[pInt2.value % 36]);
                } catch (Exception unused) {
                }
                if (t3.a(sb6.toString(), this.f154910h, this.f154911i)) {
                    System.currentTimeMillis();
                    bool = Boolean.TRUE;
                    SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.model.RemoveSnsTask$simpleClean");
                } else {
                    bool = Boolean.FALSE;
                    SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.model.RemoveSnsTask$simpleClean");
                }
            }
        } else {
            bool = Boolean.FALSE;
            SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.model.RemoveSnsTask$simpleClean");
        }
        SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.model.RemoveSnsTask$simpleClean");
        return bool;
    }

    @Override // com.tencent.mm.pluginsdk.model.x2
    public ExecutorService b() {
        SnsMethodCalculate.markStartTimeMs("getExecutor", "com.tencent.mm.plugin.sns.model.RemoveSnsTask$simpleClean");
        ExecutorService executorServiceKa = l4.Ka();
        SnsMethodCalculate.markEndTimeMs("getExecutor", "com.tencent.mm.plugin.sns.model.RemoveSnsTask$simpleClean");
        return executorServiceKa;
    }

    @Override // com.tencent.mm.pluginsdk.model.x2
    public void c(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.RemoveSnsTask$simpleClean");
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.RemoveSnsTask$simpleClean");
        boolean z16 = t3.f154925e;
        SnsMethodCalculate.markStartTimeMs("access$008", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
        t3 t3Var = this.f154912j;
        t3Var.f154929c++;
        SnsMethodCalculate.markEndTimeMs("access$008", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
        if (((Boolean) obj).booleanValue()) {
            SnsMethodCalculate.markStartTimeMs("getNextFile", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
            PInt pInt = this.f154909g;
            int i16 = pInt.value + 1;
            PInt pInt2 = this.f154908f;
            if (i16 >= 36) {
                pInt.value = 0;
                pInt2.value = (pInt2.value + 1) % 36;
                SnsMethodCalculate.markEndTimeMs("getNextFile", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
            } else {
                pInt.value = i16 % 36;
                SnsMethodCalculate.markEndTimeMs("getNextFile", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
            }
            SharedPreferences sharedPreferences = this.f154905c;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putInt(this.f154906d, pInt2.value).apply();
                sharedPreferences.edit().putInt(this.f154907e, pInt.value).apply();
                SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
                SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
            }
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
            com.tencent.mm.sdk.platformtools.q3 q3Var = t3Var.f154930d;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
            q3Var.sendEmptyMessageDelayed(0, 20000L);
        }
        SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
        t3Var.f154927a = false;
        SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.RemoveSnsTask$simpleClean");
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.RemoveSnsTask$simpleClean");
    }
}
