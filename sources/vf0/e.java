package vf0;

import android.database.Cursor;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.autogen.events.GetSnsVideoFeatureGroupEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.tg;
import gl.o6;
import java.util.ArrayList;
import java.util.Iterator;
import pg0.f;

/* loaded from: classes9.dex */
public class e extends b {

    /* renamed from: b, reason: collision with root package name */
    public static final e f381307b = new e();

    @Override // vf0.b
    public boolean a() throws Throwable {
        yf0.e eVar;
        if (!(x8.O(qy1.d.g().j("clicfg_plugin_kara_label_collect_open", "1", false, true), 1) != 0)) {
            m2.j("Kara.TrainDataCollector", "no working", null);
            return false;
        }
        m2.j("Kara.TrainDataCollector", "run", null);
        wf0.d dVarA = wf0.c.a();
        long jCurrentTimeMillis = System.currentTimeMillis() - 86400000;
        boolean z16 = x8.O(qy1.d.g().j("clicfg_plugin_kara_is_save_data_local", "1", false, true), 1) != 0;
        dVarA.getClass();
        ArrayList arrayList = new ArrayList();
        Cursor cursorJ = dVarA.f391539d.j("select * from KeyNodeInfo where is_train_data_upload_finished=false and happen_time<=?", new String[]{String.valueOf(jCurrentTimeMillis)});
        while (cursorJ.moveToNext()) {
            try {
                o6 o6Var = new o6();
                o6Var.convertFrom(cursorJ);
                arrayList.add(o6Var);
            } catch (Throwable th6) {
                if (cursorJ != null) {
                    cursorJ.close();
                }
                throw th6;
            }
        }
        cursorJ.close();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            o6 o6Var2 = (o6) it.next();
            if (AppExplicitBackgroundOwner.INSTANCE.isBackground()) {
                m2.j("Kara.TrainDataCollector", "background, skip", null);
                return true;
            }
            if (o6Var2.field_type.equals("MomentVideo")) {
                m2.j("Kara.TrainDataCollector", "begin: %s %s", o6Var2.field_type, o6Var2.field_id);
                String str = o6Var2.field_type;
                String str2 = o6Var2.field_id;
                if (str.equals("MomentVideo")) {
                    GetSnsVideoFeatureGroupEvent getSnsVideoFeatureGroupEvent = new GetSnsVideoFeatureGroupEvent();
                    tg tgVar = getSnsVideoFeatureGroupEvent.f51764g;
                    tgVar.f214158a = str2;
                    getSnsVideoFeatureGroupEvent.e();
                    eVar = tgVar.f214159b;
                } else {
                    eVar = null;
                }
                if (eVar == null || o6Var2.field_happen_time <= 0) {
                    o6Var2.field_is_train_data_upload_finished = true;
                    dVarA.G0(o6Var2);
                    m2.e("Kara.TrainDataCollector", "GetSnsVideoFeatureGroupEvent %s null", o6Var2.field_id);
                } else {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    eVar.build();
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                    m2.j("Kara.TrainDataCollector", "build time:" + jCurrentTimeMillis3, null);
                    qf0.e eVar2 = new qf0.e(o6Var2.field_type, o6Var2.field_id);
                    eVar2.f336430m = jCurrentTimeMillis3;
                    eVar2.a();
                    int i16 = o6Var2.field_recall_time > 0 ? 1 : 0;
                    f.a(eVar, o6Var2.field_type, i16, String.format("%.4f", Double.valueOf(Double.valueOf(o6Var2.field_happen_time).doubleValue() / 1000.0d)), String.format("%.4f", Double.valueOf(Double.valueOf(o6Var2.field_recall_time).doubleValue() / 1000.0d)));
                    o6Var2.field_is_train_data_upload_finished = true;
                    dVarA.G0(o6Var2);
                    m2.j("Kara.TrainDataCollector", "update succ: %s %s", o6Var2.field_type, o6Var2.field_id);
                    if (z16) {
                        String str3 = o6Var2.field_type;
                        String str4 = o6Var2.field_id;
                        String strH = eVar.h();
                        if (wf0.c.f391536b == null) {
                            wf0.c.b();
                        }
                        wf0.c.f391536b.G0(str3, str4, strH, i16);
                    }
                }
            }
        }
        return true;
    }

    @Override // vf0.b
    public long b() {
        return 3600000L;
    }

    @Override // vf0.b
    public String c() {
        return "TrainData";
    }
}
