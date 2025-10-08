package vf0;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.o6;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class d extends b {

    /* renamed from: b, reason: collision with root package name */
    public static final d f381306b = new d();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vf0.b
    public boolean a() {
        boolean z16 = true;
        Object[] objArr = null;
        if ((x8.O(qy1.d.g().j("clicfg_plugin_kara_prophet_collect_open", "1", false, true), 1) != 0) != true) {
            m2.j("Kara.FullLinkDataCollector", "no working", null);
            return false;
        }
        wf0.d dVarA = wf0.c.a();
        long jCurrentTimeMillis = System.currentTimeMillis() - 86400000;
        dVarA.getClass();
        ArrayList arrayList = new ArrayList();
        Cursor cursorJ = dVarA.f391539d.j("select * from KeyNodeInfo where is_full_links_data_collector_finished=false and happen_time<=?", new String[]{String.valueOf(jCurrentTimeMillis)});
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
            if (o6Var2.field_type.equals("MomentVideo")) {
                m2.j("Kara.FullLinkDataCollector", "begin: %s %s", o6Var2.field_type, o6Var2.field_id);
                o6Var2.field_is_full_links_data_collector_finished = z16;
                dVarA.G0(o6Var2);
            }
            if (o6Var2.field_happen_time <= 0) {
                m2.j("Kara.FullLinkDataCollector", "no happened", objArr);
            } else if (o6Var2.field_predict_time <= 0) {
                m2.j("Kara.FullLinkDataCollector", "no predict", objArr);
            } else {
                pg0.c cVar = new pg0.c();
                cVar.f326959a = o6Var2.field_type;
                cVar.f326960b = (a0.c() ? 1 : 0) ^ (z16 ? 1 : 0);
                double dDoubleValue = Double.valueOf(o6Var2.field_happen_time).doubleValue() / 1000.0d;
                cVar.f326961c = dDoubleValue == 0.0d ? "" : String.format("%.4f", Double.valueOf(dDoubleValue));
                double dDoubleValue2 = Double.valueOf(o6Var2.field_predict_time).doubleValue() / 1000.0d;
                cVar.f326962d = dDoubleValue2 == 0.0d ? "" : String.format("%.4f", Double.valueOf(dDoubleValue2));
                double dDoubleValue3 = Double.valueOf(o6Var2.field_prepare_time).doubleValue() / 1000.0d;
                cVar.f326963e = dDoubleValue3 == 0.0d ? "" : String.format("%.4f", Double.valueOf(dDoubleValue3));
                double dDoubleValue4 = Double.valueOf(o6Var2.field_extract_time).doubleValue() / 1000.0d;
                cVar.f326964f = dDoubleValue4 == 0.0d ? "" : String.format("%.4f", Double.valueOf(dDoubleValue4));
                double dDoubleValue5 = Double.valueOf(o6Var2.field_recall_time).doubleValue() / 1000.0d;
                cVar.f326965g = dDoubleValue5 == 0.0d ? "" : String.format("%.4f", Double.valueOf(dDoubleValue5));
                float f16 = o6Var2.field_prediction;
                cVar.f326966h = ((double) f16) == 0.0d ? "" : String.format("%.4f", Float.valueOf(f16));
                cVar.f326967i = String.valueOf(o6Var2.field_positive);
                String str = o6Var2.field_desc;
                if (str == null) {
                    str = "";
                }
                cVar.f326968j = str;
                double dDoubleValue6 = Double.valueOf(o6Var2.field_time_on_predict).doubleValue() / 1000.0d;
                cVar.f326969k = dDoubleValue6 == 0.0d ? "" : String.format("%.4f", Double.valueOf(dDoubleValue6));
                String str2 = o6Var2.field_error_on_predict;
                if (str2 == null) {
                    str2 = "";
                }
                cVar.f326970l = str2;
                double dDoubleValue7 = Double.valueOf(o6Var2.field_time_on_extract).doubleValue() / 1000.0d;
                cVar.f326971m = dDoubleValue7 == 0.0d ? "" : String.format("%.4f", Double.valueOf(dDoubleValue7));
                double dDoubleValue8 = Double.valueOf(o6Var2.field_time_on_extract_all_feature).doubleValue() / 1000.0d;
                cVar.f326974p = dDoubleValue8 == 0.0d ? "" : String.format("%.4f", Double.valueOf(dDoubleValue8));
                String str3 = o6Var2.field_model_heaviest_features;
                if (str3 == null) {
                    str3 = "";
                }
                cVar.f326972n = str3;
                String str4 = o6Var2.field_model_null_features;
                if (str4 == null) {
                    str4 = "";
                }
                cVar.f326973o = str4;
                String str5 = o6Var2.field_error_on_extract_all_feature;
                if (str5 == null) {
                    str5 = "";
                }
                cVar.f326975q = str5;
                String str6 = o6Var2.field_all_heaviest_features;
                if (str6 == null) {
                    str6 = "";
                }
                cVar.f326976r = str6;
                String str7 = o6Var2.field_all_null_features;
                if (str7 == null) {
                    str7 = "";
                }
                cVar.f326977s = str7;
                cVar.f326978t = String.valueOf(o6Var2.field_version);
                if (cVar.f326959a.equals("MomentVideo") && dDoubleValue2 > 0.0d) {
                    boolean z17 = o6Var2.field_recall_time > 0;
                    boolean z18 = o6Var2.field_positive == 1;
                    boolean z19 = o6Var2.field_predict_type == 1;
                    if (z17 && z18) {
                        pg0.e.a(z19 ? 248L : 255L);
                    }
                    if (z17 && !z18) {
                        pg0.e.a(z19 ? 245L : 252L);
                    }
                    if (!z17 && z18) {
                        pg0.e.a(z19 ? 247L : 254L);
                    }
                    if (!z17 && !z18) {
                        pg0.e.a(z19 ? 246L : 253L);
                    }
                    if (z18) {
                        pg0.e.a(z19 ? 244L : 251L);
                    } else {
                        pg0.e.a(z19 ? 243L : 250L);
                    }
                    pg0.d.a(cVar.f326959a, cVar);
                }
                if (cVar.f326959a.equals("LiveHomeRedDot") && dDoubleValue2 > 0.0d && o6Var2.field_is_train_data_upload_finished) {
                    o6Var2.field_is_full_links_data_collector_finished = true;
                    dVarA.G0(o6Var2);
                    boolean z26 = o6Var2.field_recall_time > 0;
                    boolean z27 = o6Var2.field_positive == 1;
                    if (z26 && z27) {
                        pg0.e.a(241L);
                    }
                    if (z26 && !z27) {
                        pg0.e.a(238L);
                    }
                    if (!z26 && z27) {
                        pg0.e.a(240L);
                    }
                    if (!z26 && !z27) {
                        pg0.e.a(239L);
                    }
                    if (z27) {
                        pg0.e.a(237L);
                    } else {
                        pg0.e.a(236L);
                    }
                    pg0.d.a(cVar.f326959a, cVar);
                }
                m2.j("Kara.FullLinkDataCollector", "finish: %s %s", o6Var2.field_type, o6Var2.field_id);
                objArr = null;
                z16 = true;
            }
        }
        return z16 ? 1 : 0;
    }

    @Override // vf0.b
    public long b() {
        return 1800000L;
    }

    @Override // vf0.b
    public String c() {
        return "ProphetCollector";
    }
}
