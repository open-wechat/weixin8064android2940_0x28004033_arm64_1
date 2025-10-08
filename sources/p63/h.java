package p63;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class h implements c {

    /* renamed from: a, reason: collision with root package name */
    public d f325291a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f325292b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f325293c = new CopyOnWriteArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList f325294d = new CopyOnWriteArrayList();

    public static final boolean a(h hVar, String str, List list, String str2, String str3, String str4) {
        Object next;
        hVar.getClass();
        if (TextUtils.isEmpty(str)) {
            m2.s("MMMarsTaskDistributor", str2 + " by jni " + str3 + " return for invalid mediaId:" + str, null);
            return false;
        }
        if (!list.isEmpty()) {
            return true;
        }
        Iterator it = hVar.f325294d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (o.b(((f) next).f325288a, str)) {
                break;
            }
        }
        f fVar = (f) next;
        if (fVar == null) {
            return false;
        }
        m2.s("MMMarsTaskDistributor", str2 + " by jni " + str3 + " return for not containsKey task:" + fVar.f325289b + " msg:" + str4, null);
        return false;
    }

    public boolean b(b task) {
        String str;
        Object next;
        o.g(task, "task");
        if (!(task instanceof q63.d)) {
            m2.s("MMMarsTaskDistributor", "cancelTask failed for unknown task:" + task, null);
            return true;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f325293c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            str = task.f325284h;
            if (!zHasNext) {
                next = null;
                break;
            }
            next = it.next();
            if (o.b(((q63.d) next).f325284h, str)) {
                break;
            }
        }
        if (((q63.d) next) != null) {
            copyOnWriteArrayList.remove(task);
            m2.j("MMMarsTaskDistributor", "cancelTask success for download task:" + task, null);
            return true;
        }
        m2.s("MMMarsTaskDistributor", "cancelTask failed for null download taskId:" + str + " task:" + task, null);
        return false;
    }

    public List c(String str) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        if (TextUtils.isEmpty(str)) {
            m2.s("MMMarsTaskDistributor", "getDownloadTaskListByMediaId failed for mediaId:NULL", null);
            return copyOnWriteArrayList;
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = this.f325293c;
        ArrayList arrayList = new ArrayList();
        for (Object obj : copyOnWriteArrayList2) {
            if (o.b(((q63.d) obj).f325283g, str)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            copyOnWriteArrayList.add((q63.d) it.next());
        }
        return copyOnWriteArrayList;
    }

    public List d(String str) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        if (TextUtils.isEmpty(str)) {
            m2.s("MMMarsTaskDistributor", "getPreloadTaskListByMediaId failed for mediaId:NULL", null);
            return copyOnWriteArrayList;
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = this.f325292b;
        ArrayList arrayList = new ArrayList();
        Iterator it = copyOnWriteArrayList2.iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            s.e.a(it5.next());
            copyOnWriteArrayList.add(null);
        }
        return copyOnWriteArrayList;
    }

    public boolean e(b task) {
        String str;
        Object next;
        o.g(task, "task");
        if (task instanceof q63.d) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f325293c;
            Iterator it = copyOnWriteArrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                str = task.f325284h;
                if (!zHasNext) {
                    next = null;
                    break;
                }
                next = it.next();
                if (o.b(((q63.d) next).f325284h, str)) {
                    break;
                }
            }
            if (((q63.d) next) != null) {
                m2.s("MMMarsTaskDistributor", "submitTask failed for duplicated download task:" + task, null);
                return false;
            }
            List listD = d(task.f325283g);
            Iterator it5 = ((CopyOnWriteArrayList) listD).iterator();
            while (it5.hasNext()) {
                m0.a(this.f325292b).remove((b) it5.next());
            }
            if (!r7.isEmpty()) {
                m2.s("MMMarsTaskDistributor", "submitTask remove same preload task:" + task + " list:" + listD, null);
            }
            copyOnWriteArrayList.add(task);
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.f325294d;
            if (copyOnWriteArrayList2.size() > 200) {
                copyOnWriteArrayList2.remove(0);
            }
            copyOnWriteArrayList2.add(new f(str, task.toString()));
            m2.s("MMMarsTaskDistributor", "submitTask success for download task:" + task + " size:" + copyOnWriteArrayList.size() + " downloading:[" + copyOnWriteArrayList + ']', null);
        } else {
            m2.s("MMMarsTaskDistributor", "submitTask failed for unknown task:" + task, null);
        }
        return true;
    }
}
