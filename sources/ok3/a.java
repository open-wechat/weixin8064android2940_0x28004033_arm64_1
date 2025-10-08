package ok3;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import com.eclipsesource.mmv8.Platform;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import eo.r0;
import i80.p;
import i80.v;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import qk3.h;
import wq4.am;

/* loaded from: classes6.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static Map f320348a = new ConcurrentHashMap();

    public static void a(Context context, final v vVar) {
        final int iHashCode = context.hashCode();
        am amVar = new am();
        amVar.f394891e = UUID.randomUUID().toString();
        HashMap map = new HashMap();
        if (vVar != null) {
            try {
                String str = vVar.f268238h;
                if (str != null) {
                    map.put("heading", r0.b(str, ProtocolPackage.ServerEncoding));
                }
            } catch (UnsupportedEncodingException unused) {
                m2.e("SelectTextUILogic", "", null);
            }
            map.put("businessType", String.valueOf(vVar.f268239i));
        }
        String strC = o1.f(11).c();
        map.put("lang", k2.f(a3.f181960a));
        map.put("platform", Platform.ANDROID);
        map.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, String.valueOf(o1.a(11)));
        map.put(DownloadInfo.NETTYPE, o1.b());
        map.put("isClientLoading", "1");
        map.put("wechatVersion", z.f182622g);
        StringBuffer stringBuffer = new StringBuffer("file://");
        stringBuffer.append(strC);
        stringBuffer.append("?");
        stringBuffer.append(o1.j(map));
        amVar.f394892f = stringBuffer.toString();
        final h hVar = new h(context, amVar, vVar.f268241k);
        hVar.show();
        hVar.getWindow().setLayout(-1, -1);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: ok3.a$$a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Object obj = new Object();
                ArrayList arrayList = new ArrayList();
                v vVar2 = vVar;
                arrayList.add(vVar2);
                h hVar2 = hVar;
                arrayList.add(hVar2);
                int i16 = iHashCode;
                arrayList.add(Integer.valueOf(i16));
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/remark/selecttext/SelectTextUILogic", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", obj, array);
                Object obj2 = new Object();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(vVar2);
                arrayList2.add(hVar2);
                arrayList2.add(Integer.valueOf(i16));
                arrayList2.add(view);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/remark/selecttext/SelectTextUILogic", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", obj2, array2);
                p pVar = vVar2.f268234d;
                if (pVar != null) {
                    pVar.a(vVar2.f268235e);
                    hVar2.dismiss();
                    ((ConcurrentHashMap) a.f320348a).remove(Integer.valueOf(i16));
                }
                ie0.a.h(new Object(), "com/tencent/mm/plugin/remark/selecttext/SelectTextUILogic", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                ie0.a.h(new Object(), "com/tencent/mm/plugin/remark/selecttext/SelectTextUILogic", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        };
        Button button = hVar.f337775n;
        if (button != null) {
            button.setOnClickListener(onClickListener);
        }
        vVar.f268240j = hVar.f337775n;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        f320348a = concurrentHashMap;
        concurrentHashMap.put(Integer.valueOf(iHashCode), vVar);
    }
}
