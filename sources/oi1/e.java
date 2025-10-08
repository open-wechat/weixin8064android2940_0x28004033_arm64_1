package oi1;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Message;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import wq4.fz2;
import wq4.gz2;

/* loaded from: classes9.dex */
public final class e implements n3 {

    /* renamed from: d, reason: collision with root package name */
    public static final e f319948d = new e();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        o.g(it, "it");
        switch (it.what) {
            case 10000:
                try {
                    Object obj = it.obj;
                    h65.c cVar = obj instanceof h65.c ? (h65.c) obj : null;
                    if (cVar != null) {
                        g gVar = g.f319950a;
                        fz2 fz2Var = (fz2) cVar.a(0);
                        Object objA = cVar.a(1);
                        o.f(objA, "$2(...)");
                        Intent intent = (Intent) objA;
                        Object objA2 = cVar.a(2);
                        o.f(objA2, "$3(...)");
                        long jLongValue = ((Number) objA2).longValue();
                        fz2 fz2VarM = gVar.m(fz2Var != null ? fz2Var.f399516h : 0);
                        ComponentName component = intent.getComponent();
                        g.f319955f.f327464d = component != null ? component.getClassName() : null;
                        Iterator it5 = g.f319956g.iterator();
                        while (it5.hasNext()) {
                            ((ni1.a) it5.next()).m(fz2VarM, intent, jLongValue);
                        }
                    }
                } catch (Exception e16) {
                    m2.e("MicroMsg.PageLifecycleMonitor", "MSG_ON_START_ACTIVITY err! " + e16.getMessage(), null);
                }
                return true;
            case 10001:
                try {
                    Object obj2 = it.obj;
                    h65.b bVar = obj2 instanceof h65.b ? (h65.b) obj2 : null;
                    if (bVar != null) {
                        g gVar2 = g.f319950a;
                        Object objA3 = bVar.a(0);
                        o.f(objA3, "$1(...)");
                        g.a(gVar2, (fz2) objA3, (Intent) bVar.a(1));
                    }
                } catch (Exception e17) {
                    m2.e("MicroMsg.PageLifecycleMonitor", "MSG_ON_ACTIVITY_CREATE err! " + e17.getMessage(), null);
                }
                return true;
            case 10002:
                try {
                    Object obj3 = it.obj;
                    h65.b bVar2 = obj3 instanceof h65.b ? (h65.b) obj3 : null;
                    if (bVar2 != null) {
                        g gVar3 = g.f319950a;
                        Object objA4 = bVar2.a(0);
                        o.f(objA4, "$1(...)");
                        fz2 fz2Var2 = (fz2) objA4;
                        Object objA5 = bVar2.a(1);
                        o.f(objA5, "$2(...)");
                        Intent intent2 = (Intent) objA5;
                        gVar3.o("on_new_intent", fz2Var2);
                        fz2 fz2VarM2 = gVar3.m(fz2Var2.f399516h);
                        if (fz2VarM2 != null) {
                            Iterator it6 = g.f319956g.iterator();
                            while (it6.hasNext()) {
                                ((ni1.a) it6.next()).j(fz2VarM2, intent2, fz2Var2.f399519n);
                            }
                        }
                    }
                } catch (Exception e18) {
                    m2.e("MicroMsg.PageLifecycleMonitor", "MSG_ON_ACTIVITY_NEW_INTENT err! " + e18.getMessage(), null);
                }
                return true;
            case CodecError.CONFIG_SURFACE_NULL /* 10003 */:
                try {
                    Object obj4 = it.obj;
                    h65.b bVar3 = obj4 instanceof h65.b ? (h65.b) obj4 : null;
                    if (bVar3 != null) {
                        g gVar4 = g.f319950a;
                        Object objA6 = bVar3.a(0);
                        o.f(objA6, "$1(...)");
                        g.e(gVar4, (fz2) objA6, (Intent) bVar3.a(1));
                    }
                } catch (Exception e19) {
                    m2.e("MicroMsg.PageLifecycleMonitor", "MSG_ON_ACTIVITY_START err! " + e19.getMessage(), null);
                }
                return true;
            case CodecError.CONFIG_SURFACE_NOT_VALID /* 10004 */:
                try {
                    Object obj5 = it.obj;
                    h65.b bVar4 = obj5 instanceof h65.b ? (h65.b) obj5 : null;
                    if (bVar4 != null) {
                        g gVar5 = g.f319950a;
                        Object objA7 = bVar4.a(0);
                        o.f(objA7, "$1(...)");
                        g.d(gVar5, (fz2) objA7, (Intent) bVar4.a(1));
                    }
                } catch (Exception e26) {
                    m2.e("MicroMsg.PageLifecycleMonitor", "MSG_ON_ACTIVITY_RESUME err! " + e26.getMessage(), null);
                }
                return true;
            case 10005:
                try {
                    Object obj6 = it.obj;
                    h65.b bVar5 = obj6 instanceof h65.b ? (h65.b) obj6 : null;
                    if (bVar5 != null) {
                        g gVar6 = g.f319950a;
                        Object objA8 = bVar5.a(0);
                        o.f(objA8, "$1(...)");
                        g.c(gVar6, (fz2) objA8, (Intent) bVar5.a(1));
                    }
                } catch (Exception e27) {
                    m2.e("MicroMsg.PageLifecycleMonitor", "MSG_ON_ACTIVITY_PAUSE err! " + e27.getMessage(), null);
                }
                return true;
            case 10006:
                try {
                    Object obj7 = it.obj;
                    h65.b bVar6 = obj7 instanceof h65.b ? (h65.b) obj7 : null;
                    if (bVar6 != null) {
                        g gVar7 = g.f319950a;
                        Object objA9 = bVar6.a(0);
                        o.f(objA9, "$1(...)");
                        g.f(gVar7, (fz2) objA9, (Intent) bVar6.a(1));
                    }
                } catch (Exception e28) {
                    m2.e("MicroMsg.PageLifecycleMonitor", "MSG_ON_ACTIVITY_STOP err! " + e28.getMessage(), null);
                }
                return true;
            case CdnLogic.kMediaTypeFavoriteBigFile /* 10007 */:
                try {
                    Object obj8 = it.obj;
                    h65.b bVar7 = obj8 instanceof h65.b ? (h65.b) obj8 : null;
                    if (bVar7 != null) {
                        g gVar8 = g.f319950a;
                        Object objA10 = bVar7.a(0);
                        o.f(objA10, "$1(...)");
                        gVar8.o("on_finish", (fz2) objA10);
                    }
                } catch (Exception e29) {
                    m2.e("MicroMsg.PageLifecycleMonitor", "MSG_ON_ACTIVITY_FINISH err! " + e29.getMessage(), null);
                }
                return true;
            case 10008:
                try {
                    Object obj9 = it.obj;
                    h65.b bVar8 = obj9 instanceof h65.b ? (h65.b) obj9 : null;
                    if (bVar8 != null) {
                        g gVar9 = g.f319950a;
                        Object objA11 = bVar8.a(0);
                        o.f(objA11, "$1(...)");
                        gVar9.o("on_save_state", (fz2) objA11);
                    }
                } catch (Exception e36) {
                    m2.e("MicroMsg.PageLifecycleMonitor", "MSG_ON_ACTIVITY_SAVE_STATE err! " + e36.getMessage(), null);
                }
                return true;
            case 10009:
                try {
                    Object obj10 = it.obj;
                    h65.b bVar9 = obj10 instanceof h65.b ? (h65.b) obj10 : null;
                    if (bVar9 != null) {
                        g gVar10 = g.f319950a;
                        Object objA12 = bVar9.a(0);
                        o.f(objA12, "$1(...)");
                        g.b(gVar10, (fz2) objA12, (Intent) bVar9.a(1));
                    }
                } catch (Exception e37) {
                    m2.e("MicroMsg.PageLifecycleMonitor", "MSG_ON_ACTIVITY_DESTROY err! " + e37.getMessage(), null);
                }
                return true;
            case 10010:
                try {
                    Object obj11 = it.obj;
                    h65.c cVar2 = obj11 instanceof h65.c ? (h65.c) obj11 : null;
                    if (cVar2 != null) {
                        g gVar11 = g.f319950a;
                        Object objA13 = cVar2.a(0);
                        o.f(objA13, "$1(...)");
                        Object objA14 = cVar2.a(1);
                        o.f(objA14, "$2(...)");
                        ((Boolean) objA14).booleanValue();
                        gVar11.o("on_move_to_back", (fz2) objA13);
                    }
                } catch (Exception e38) {
                    m2.e("MicroMsg.PageLifecycleMonitor", "MSG_ON_ACTIVITY_MOVE_TO_TASK_BACK err! " + e38.getMessage(), null);
                }
                return true;
            case CdnLogic.kMediaTypeBeatificFile /* 10011 */:
                try {
                    Object obj12 = it.obj;
                    h65.b bVar10 = obj12 instanceof h65.b ? (h65.b) obj12 : null;
                    if (bVar10 != null) {
                        g gVar12 = g.f319950a;
                        Object objA15 = bVar10.a(0);
                        o.f(objA15, "$1(...)");
                        g.h(gVar12, (gz2) objA15, (Intent) bVar10.a(1));
                    }
                } catch (Exception e39) {
                    m2.e("MicroMsg.PageLifecycleMonitor", "MSG_ON_FRAGMENT_RESUME err! " + e39.getMessage(), null);
                }
                return true;
            case 10012:
                try {
                    Object obj13 = it.obj;
                    h65.b bVar11 = obj13 instanceof h65.b ? (h65.b) obj13 : null;
                    if (bVar11 != null) {
                        g gVar13 = g.f319950a;
                        Object objA16 = bVar11.a(0);
                        o.f(objA16, "$1(...)");
                        gz2 gz2Var = (gz2) objA16;
                        Intent intent3 = (Intent) bVar11.a(1);
                        gz2 gz2Var2 = (gz2) ((LinkedHashMap) g.f319954e).get(Integer.valueOf(gz2Var.f400412g));
                        if (gz2Var2 != null) {
                            fz2 fz2VarM3 = gVar13.m(gz2Var.f400418p);
                            if (fz2VarM3 == null) {
                                fz2VarM3 = g.f319955f.a("on_resume");
                            }
                            if (fz2VarM3 != null) {
                                gz2Var2.f400416n = gz2Var.f400416n;
                                gVar13.l(fz2VarM3, gz2Var2, intent3);
                                LinkedList linkedList = fz2VarM3.f399521p;
                                if (linkedList != null) {
                                    linkedList.remove(gz2Var2);
                                }
                            }
                        }
                    }
                } catch (Exception e46) {
                    m2.e("MicroMsg.PageLifecycleMonitor", "MSG_ON_FRAGMENT_PAUSE err! " + e46.getMessage(), null);
                }
                return true;
            case 10013:
                try {
                    Object obj14 = it.obj;
                    h65.b bVar12 = obj14 instanceof h65.b ? (h65.b) obj14 : null;
                    if (bVar12 != null) {
                        g gVar14 = g.f319950a;
                        Object objA17 = bVar12.a(0);
                        o.f(objA17, "$1(...)");
                        g.g(gVar14, (gz2) objA17, (Intent) bVar12.a(1));
                    }
                } catch (Exception e47) {
                    m2.e("MicroMsg.PageLifecycleMonitor", "MSG_ON_FRAGMENT_DESTROY err! " + e47.getMessage(), null);
                }
                return true;
            default:
                return true;
        }
    }
}
