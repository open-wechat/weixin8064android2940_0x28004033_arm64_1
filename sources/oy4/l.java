package oy4;

import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigMvvmItem_AskShare;
import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigMvvmItem_ItemFactoryCustomSupport;
import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigMvvmItem_NewStyle;
import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigMvvmItem_Note;
import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigMvvmItem_Record;
import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigMvvmItem_Url;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class l {

    /* renamed from: b */
    public static final k f323156b = new k(null);

    /* renamed from: c */
    public static final Class[] f323157c;

    /* renamed from: d */
    public static final List f323158d;

    /* renamed from: e */
    public static final Map f323159e;

    /* renamed from: a */
    public final int[] f323160a = new int[6];

    static {
        Class[] clsArr = {RepairerConfigMvvmItem_Record.class, RepairerConfigMvvmItem_Url.class, RepairerConfigMvvmItem_Note.class, RepairerConfigMvvmItem_NewStyle.class, RepairerConfigMvvmItem_ItemFactoryCustomSupport.class, RepairerConfigMvvmItem_AskShare.class};
        f323157c = clsArr;
        ArrayList arrayList = new ArrayList(clsArr.length);
        for (Class cls : clsArr) {
            arrayList.add(((ur4.h) cls.newInstance()).j());
        }
        f323158d = arrayList;
        f323159e = new LinkedHashMap();
    }

    public l() {
        a();
    }

    public static final boolean b(Class clazz) {
        k kVar = f323156b;
        o.g(clazz, "clazz");
        return kVar.a(clazz, false);
    }

    public final boolean a() {
        boolean z16 = false;
        for (int i16 = 0; i16 < 6; i16++) {
            int iC = qy1.d.g().c((ur4.d) f323157c[i16].newInstance());
            int[] iArr = this.f323160a;
            if (iC != iArr[i16]) {
                iArr[i16] = iC;
                z16 = true;
            }
        }
        return z16;
    }
}
