package gw0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import wq4.oh5;
import wq4.ou3;

/* loaded from: classes7.dex */
public class z {

    /* renamed from: a, reason: collision with root package name */
    public final String f256611a;

    /* renamed from: b, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f256612b;

    /* renamed from: d, reason: collision with root package name */
    public final ReadWriteLock f256614d = new ReentrantReadWriteLock();

    /* renamed from: e, reason: collision with root package name */
    public final StringBuilder f256615e = new StringBuilder();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f256616f = new LinkedList();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f256613c = new LinkedHashMap();

    public z(String str) {
        this.f256611a = str;
    }

    public boolean a(z zVar) {
        if (zVar == null) {
            return false;
        }
        ((ReentrantReadWriteLock) this.f256614d).readLock().lock();
        for (y yVar : this.f256613c.values()) {
            y yVar2 = new y(this, zVar.f256611a);
            yVar2.f256604d = yVar.f256604d;
            zVar.f256613c.put(yVar2.f256601a, yVar2);
        }
        ((ReentrantReadWriteLock) this.f256614d).readLock().unlock();
        return true;
    }

    public String b() {
        m2.j("MicroMsg.ShortSentenceContainer", "createNewShortSentence", null);
        ReadWriteLock readWriteLock = this.f256614d;
        ((ReentrantReadWriteLock) readWriteLock).writeLock().lock();
        y yVar = new y(this);
        LinkedHashMap linkedHashMap = this.f256613c;
        String str = yVar.f256601a;
        linkedHashMap.put(str, yVar);
        ((ReentrantReadWriteLock) readWriteLock).writeLock().unlock();
        return str;
    }

    public void c(int i16) {
        m2.j("MicroMsg.ShortSentenceContainer", "cutShortSentence markEnd:%s", Integer.valueOf(i16));
        if (i16 < 0) {
            throw new IllegalStateException("splitShortSentence file mark less than zero. mark: " + i16);
        }
        ((ReentrantReadWriteLock) this.f256614d).readLock().lock();
        yVar = null;
        if (this.f256613c.size() == 0) {
            m2.e("MicroMsg.ShortSentenceContainer", "splitShortSentence there is no last one", null);
            ((ReentrantReadWriteLock) this.f256614d).readLock().unlock();
            return;
        }
        for (y yVar : this.f256613c.values()) {
        }
        if (yVar == null) {
            throw new IllegalStateException("splitShortSentence last info is null");
        }
        yVar.f256604d = i16;
        ((ReentrantReadWriteLock) this.f256614d).readLock().unlock();
    }

    public LinkedList d() {
        LinkedList linkedList = new LinkedList();
        ReadWriteLock readWriteLock = this.f256614d;
        ((ReentrantReadWriteLock) readWriteLock).readLock().lock();
        for (y yVar : this.f256613c.values()) {
            if (yVar.f256602b) {
                oh5 oh5Var = new oh5();
                oh5Var.f406577d = yVar.f256601a;
                oh5Var.f406578e = true;
                linkedList.add(oh5Var);
            }
        }
        ((ReentrantReadWriteLock) readWriteLock).readLock().unlock();
        return linkedList;
    }

    public List e() {
        ArrayList arrayList = new ArrayList();
        ReadWriteLock readWriteLock = this.f256614d;
        ((ReentrantReadWriteLock) readWriteLock).readLock().lock();
        for (y yVar : this.f256613c.values()) {
            if (yVar.f256602b) {
                arrayList.add(yVar.f256601a);
            }
        }
        ((ReentrantReadWriteLock) readWriteLock).readLock().unlock();
        return arrayList;
    }

    public LinkedList f() {
        LinkedList linkedList = this.f256616f;
        linkedList.clear();
        ReadWriteLock readWriteLock = this.f256614d;
        ((ReentrantReadWriteLock) readWriteLock).readLock().lock();
        Iterator it = this.f256613c.values().iterator();
        while (it.hasNext()) {
            LinkedList linkedList2 = ((y) it.next()).f256609i;
            if (linkedList2 != null) {
                Iterator it5 = linkedList2.iterator();
                while (it5.hasNext()) {
                    ou3 ou3Var = (ou3) it5.next();
                    linkedList.add(new c(ou3Var.f406813e, ou3Var.f406812d));
                }
            }
        }
        ((ReentrantReadWriteLock) readWriteLock).readLock().unlock();
        return linkedList;
    }

    public boolean g() {
        ReadWriteLock readWriteLock = this.f256614d;
        ((ReentrantReadWriteLock) readWriteLock).readLock().lock();
        LinkedHashMap linkedHashMap = this.f256613c;
        boolean z16 = true;
        if (linkedHashMap.size() == 0) {
            m2.j("MicroMsg.ShortSentenceContainer", "isAllRespEnd innerContainer.size() == 0", null);
            ((ReentrantReadWriteLock) readWriteLock).readLock().unlock();
            return true;
        }
        Iterator it = linkedHashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            y yVar = (y) it.next();
            String str = yVar.f256601a;
            if (!yVar.f256608h) {
                z16 = false;
                break;
            }
        }
        ((ReentrantReadWriteLock) readWriteLock).readLock().unlock();
        return z16;
    }

    public y h(int i16) {
        ((ReentrantReadWriteLock) this.f256614d).readLock().lock();
        y yVar = null;
        if (this.f256613c.size() == 0) {
            ((ReentrantReadWriteLock) this.f256614d).readLock().unlock();
            return null;
        }
        Iterator it = this.f256613c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            y yVar2 = (y) it.next();
            int i17 = yVar2.f256604d;
            if (!yVar2.f256603c && i16 <= yVar2.f256604d) {
                yVar = yVar2;
                break;
            }
        }
        ((ReentrantReadWriteLock) this.f256614d).readLock().unlock();
        return yVar;
    }
}
