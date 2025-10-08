package com.tencent.mapsdk.internal;

import android.view.animation.Interpolator;
import com.tencent.mapsdk.internal.iw;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes15.dex */
public final class iy extends iw {

    /* renamed from: c, reason: collision with root package name */
    private ArrayList<iw> f31369c = new ArrayList<>();

    /* renamed from: d, reason: collision with root package name */
    private HashMap<iw, e> f31370d = new HashMap<>();

    /* renamed from: e, reason: collision with root package name */
    private ArrayList<e> f31371e = new ArrayList<>();

    /* renamed from: f, reason: collision with root package name */
    private ArrayList<e> f31372f = new ArrayList<>();

    /* renamed from: g, reason: collision with root package name */
    private boolean f31373g = true;

    /* renamed from: h, reason: collision with root package name */
    private a f31374h = null;

    /* renamed from: b, reason: collision with root package name */
    boolean f31368b = false;

    /* renamed from: i, reason: collision with root package name */
    private boolean f31375i = false;

    /* renamed from: j, reason: collision with root package name */
    private long f31376j = 0;

    /* renamed from: k, reason: collision with root package name */
    private jl f31377k = null;

    /* renamed from: l, reason: collision with root package name */
    private long f31378l = -1;

    public class a implements iw.a {

        /* renamed from: b, reason: collision with root package name */
        private iy f31383b;

        public a(iy iyVar) {
            this.f31383b = iyVar;
        }

        @Override // com.tencent.mapsdk.internal.iw.a
        public final void a(iw iwVar) {
        }

        @Override // com.tencent.mapsdk.internal.iw.a
        public final void b() {
        }

        @Override // com.tencent.mapsdk.internal.iw.a
        public final void a() {
            ArrayList<iw.a> arrayList;
            iy iyVar = iy.this;
            if (iyVar.f31368b || iyVar.f31369c.size() != 0 || (arrayList = iy.this.f31367a) == null) {
                return;
            }
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                iy.this.f31367a.get(i16).a();
            }
        }

        @Override // com.tencent.mapsdk.internal.iw.a
        public final void b(iw iwVar) {
            iwVar.b(this);
            iy.this.f31369c.remove(iwVar);
            boolean z16 = true;
            ((e) this.f31383b.f31370d.get(iwVar)).f31398f = true;
            if (iy.this.f31368b) {
                return;
            }
            ArrayList arrayList = this.f31383b.f31372f;
            int size = arrayList.size();
            int i16 = 0;
            while (true) {
                if (i16 >= size) {
                    break;
                }
                if (!((e) arrayList.get(i16)).f31398f) {
                    z16 = false;
                    break;
                }
                i16++;
            }
            if (z16) {
                ArrayList<iw.a> arrayList2 = iy.this.f31367a;
                if (arrayList2 != null) {
                    ArrayList arrayList3 = (ArrayList) arrayList2.clone();
                    int size2 = arrayList3.size();
                    for (int i17 = 0; i17 < size2; i17++) {
                        ((iw.a) arrayList3.get(i17)).b(this.f31383b);
                    }
                }
                iy.d(this.f31383b);
            }
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        static final int f31386a = 0;

        /* renamed from: b, reason: collision with root package name */
        static final int f31387b = 1;

        /* renamed from: c, reason: collision with root package name */
        public e f31388c;

        /* renamed from: d, reason: collision with root package name */
        public int f31389d;

        public c(e eVar, int i16) {
            this.f31388c = eVar;
            this.f31389d = i16;
        }
    }

    public static class d implements iw.a {

        /* renamed from: a, reason: collision with root package name */
        private iy f31390a;

        /* renamed from: b, reason: collision with root package name */
        private e f31391b;

        /* renamed from: c, reason: collision with root package name */
        private int f31392c;

        public d(iy iyVar, e eVar, int i16) {
            this.f31390a = iyVar;
            this.f31391b = eVar;
            this.f31392c = i16;
        }

        private void c(iw iwVar) {
            c cVar;
            if (this.f31390a.f31368b) {
                return;
            }
            int size = this.f31391b.f31395c.size();
            int i16 = 0;
            while (true) {
                if (i16 >= size) {
                    cVar = null;
                    break;
                }
                cVar = this.f31391b.f31395c.get(i16);
                if (cVar.f31389d == this.f31392c && cVar.f31388c.f31393a == iwVar) {
                    iwVar.b(this);
                    break;
                }
                i16++;
            }
            this.f31391b.f31395c.remove(cVar);
            if (this.f31391b.f31395c.size() == 0) {
                this.f31391b.f31393a.a();
                this.f31390a.f31369c.add(this.f31391b.f31393a);
            }
        }

        @Override // com.tencent.mapsdk.internal.iw.a
        public final void a() {
        }

        @Override // com.tencent.mapsdk.internal.iw.a
        public final void b() {
        }

        @Override // com.tencent.mapsdk.internal.iw.a
        public final void a(iw iwVar) {
            if (this.f31392c == 0) {
                c(iwVar);
            }
        }

        @Override // com.tencent.mapsdk.internal.iw.a
        public final void b(iw iwVar) {
            if (this.f31392c == 1) {
                c(iwVar);
            }
        }
    }

    public static /* synthetic */ boolean d(iy iyVar) {
        iyVar.f31375i = false;
        return false;
    }

    private ArrayList<iw> i() {
        ArrayList<iw> arrayList = new ArrayList<>();
        Iterator<e> it = this.f31371e.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().f31393a);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.tencent.mapsdk.internal.iw
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public iy clone() {
        iy iyVar = (iy) super.clone();
        iyVar.f31373g = true;
        iyVar.f31368b = false;
        iyVar.f31375i = false;
        iyVar.f31369c = new ArrayList<>();
        iyVar.f31370d = new HashMap<>();
        iyVar.f31371e = new ArrayList<>();
        iyVar.f31372f = new ArrayList<>();
        HashMap map = new HashMap();
        Iterator<e> it = this.f31371e.iterator();
        while (it.hasNext()) {
            e next = it.next();
            e eVarClone = next.clone();
            map.put(next, eVarClone);
            iyVar.f31371e.add(eVarClone);
            iyVar.f31370d.put(eVarClone.f31393a, eVarClone);
            ArrayList arrayList = null;
            eVarClone.f31394b = null;
            eVarClone.f31395c = null;
            eVarClone.f31397e = null;
            eVarClone.f31396d = null;
            ArrayList<iw.a> arrayList2 = eVarClone.f31393a.f31367a;
            if (arrayList2 != null) {
                Iterator<iw.a> it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    iw.a next2 = it5.next();
                    if (next2 instanceof a) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(next2);
                    }
                }
                if (arrayList != null) {
                    Iterator it6 = arrayList.iterator();
                    while (it6.hasNext()) {
                        arrayList2.remove((iw.a) it6.next());
                    }
                }
            }
        }
        Iterator<e> it7 = this.f31371e.iterator();
        while (it7.hasNext()) {
            e next3 = it7.next();
            e eVar = (e) map.get(next3);
            ArrayList<c> arrayList3 = next3.f31394b;
            if (arrayList3 != null) {
                Iterator<c> it8 = arrayList3.iterator();
                while (it8.hasNext()) {
                    c next4 = it8.next();
                    eVar.a(new c((e) map.get(next4.f31388c), next4.f31389d));
                }
            }
        }
        return iyVar;
    }

    private void k() {
        if (!this.f31373g) {
            int size = this.f31371e.size();
            for (int i16 = 0; i16 < size; i16++) {
                e eVar = this.f31371e.get(i16);
                ArrayList<c> arrayList = eVar.f31394b;
                if (arrayList != null && arrayList.size() > 0) {
                    int size2 = eVar.f31394b.size();
                    for (int i17 = 0; i17 < size2; i17++) {
                        c cVar = eVar.f31394b.get(i17);
                        if (eVar.f31396d == null) {
                            eVar.f31396d = new ArrayList<>();
                        }
                        if (!eVar.f31396d.contains(cVar.f31388c)) {
                            eVar.f31396d.add(cVar.f31388c);
                        }
                    }
                }
                eVar.f31398f = false;
            }
            return;
        }
        this.f31372f.clear();
        ArrayList arrayList2 = new ArrayList();
        int size3 = this.f31371e.size();
        for (int i18 = 0; i18 < size3; i18++) {
            e eVar2 = this.f31371e.get(i18);
            ArrayList<c> arrayList3 = eVar2.f31394b;
            if (arrayList3 == null || arrayList3.size() == 0) {
                arrayList2.add(eVar2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        while (arrayList2.size() > 0) {
            int size4 = arrayList2.size();
            for (int i19 = 0; i19 < size4; i19++) {
                e eVar3 = (e) arrayList2.get(i19);
                this.f31372f.add(eVar3);
                ArrayList<e> arrayList5 = eVar3.f31397e;
                if (arrayList5 != null) {
                    int size5 = arrayList5.size();
                    for (int i26 = 0; i26 < size5; i26++) {
                        e eVar4 = eVar3.f31397e.get(i26);
                        eVar4.f31396d.remove(eVar3);
                        if (eVar4.f31396d.size() == 0) {
                            arrayList4.add(eVar4);
                        }
                    }
                }
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList4);
            arrayList4.clear();
        }
        this.f31373g = false;
        if (this.f31372f.size() != this.f31371e.size()) {
            throw new IllegalStateException("Circular dependencies cannot exist in AnimatorSet");
        }
    }

    @Override // com.tencent.mapsdk.internal.iw
    public final boolean f() {
        Iterator<e> it = this.f31371e.iterator();
        while (it.hasNext()) {
            if (it.next().f31393a.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mapsdk.internal.iw
    public final boolean g() {
        return this.f31375i;
    }

    private void a(iw... iwVarArr) {
        if (iwVarArr != null) {
            this.f31373g = true;
            b bVarA = a(iwVarArr[0]);
            for (int i16 = 1; i16 < iwVarArr.length; i16++) {
                bVarA.a(iwVarArr[i16]);
            }
        }
    }

    private void b(iw... iwVarArr) {
        if (iwVarArr != null) {
            this.f31373g = true;
            int i16 = 0;
            if (iwVarArr.length == 1) {
                a(iwVarArr[0]);
                return;
            }
            while (i16 < iwVarArr.length - 1) {
                b bVarA = a(iwVarArr[i16]);
                i16++;
                bVarA.b(iwVarArr[i16]);
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.iw
    public final void c() {
        this.f31368b = true;
        if (this.f31375i) {
            if (this.f31372f.size() != this.f31371e.size()) {
                k();
                Iterator<e> it = this.f31372f.iterator();
                while (it.hasNext()) {
                    e next = it.next();
                    if (this.f31374h == null) {
                        this.f31374h = new a(this);
                    }
                    next.f31393a.a(this.f31374h);
                }
            }
            jl jlVar = this.f31377k;
            if (jlVar != null) {
                jlVar.b();
            }
            if (this.f31372f.size() > 0) {
                Iterator<e> it5 = this.f31372f.iterator();
                while (it5.hasNext()) {
                    it5.next().f31393a.c();
                }
            }
            ArrayList<iw.a> arrayList = this.f31367a;
            if (arrayList != null) {
                Iterator it6 = ((ArrayList) arrayList.clone()).iterator();
                while (it6.hasNext()) {
                    ((iw.a) it6.next()).b(this);
                }
            }
            this.f31375i = false;
        }
    }

    @Override // com.tencent.mapsdk.internal.iw
    public final long d() {
        return this.f31376j;
    }

    @Override // com.tencent.mapsdk.internal.iw
    public final long e() {
        return this.f31378l;
    }

    public class b {

        /* renamed from: b, reason: collision with root package name */
        private e f31385b;

        public b(iw iwVar) {
            e eVar = (e) iy.this.f31370d.get(iwVar);
            this.f31385b = eVar;
            if (eVar == null) {
                this.f31385b = new e(iwVar);
                iy.this.f31370d.put(iwVar, this.f31385b);
                iy.this.f31371e.add(this.f31385b);
            }
        }

        private b c(iw iwVar) {
            e eVar = (e) iy.this.f31370d.get(iwVar);
            if (eVar == null) {
                eVar = new e(iwVar);
                iy.this.f31370d.put(iwVar, eVar);
                iy.this.f31371e.add(eVar);
            }
            this.f31385b.a(new c(eVar, 1));
            return this;
        }

        public final b a(iw iwVar) {
            e eVar = (e) iy.this.f31370d.get(iwVar);
            if (eVar == null) {
                eVar = new e(iwVar);
                iy.this.f31370d.put(iwVar, eVar);
                iy.this.f31371e.add(eVar);
            }
            eVar.a(new c(this.f31385b, 0));
            return this;
        }

        public final b b(iw iwVar) {
            e eVar = (e) iy.this.f31370d.get(iwVar);
            if (eVar == null) {
                eVar = new e(iwVar);
                iy.this.f31370d.put(iwVar, eVar);
                iy.this.f31371e.add(eVar);
            }
            eVar.a(new c(this.f31385b, 1));
            return this;
        }

        private b a(long j16) {
            jl jlVarB = jl.b(0.0d, 1.0d);
            jlVarB.b(j16);
            e eVar = (e) iy.this.f31370d.get(jlVarB);
            if (eVar == null) {
                eVar = new e(jlVarB);
                iy.this.f31370d.put(jlVarB, eVar);
                iy.this.f31371e.add(eVar);
            }
            this.f31385b.a(new c(eVar, 1));
            return this;
        }
    }

    private void a(Collection<iw> collection) {
        if (collection == null || collection.size() <= 0) {
            return;
        }
        this.f31373g = true;
        b bVarA = null;
        for (iw iwVar : collection) {
            if (bVarA == null) {
                bVarA = a(iwVar);
            } else {
                bVarA.a(iwVar);
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.iw
    public final void b() {
        ArrayList arrayList;
        this.f31368b = true;
        if (this.f31375i) {
            ArrayList<iw.a> arrayList2 = this.f31367a;
            if (arrayList2 != null) {
                arrayList = (ArrayList) arrayList2.clone();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((iw.a) it.next()).a();
                }
            } else {
                arrayList = null;
            }
            jl jlVar = this.f31377k;
            if (jlVar != null && jlVar.f()) {
                this.f31377k.b();
            } else if (this.f31372f.size() > 0) {
                Iterator<e> it5 = this.f31372f.iterator();
                while (it5.hasNext()) {
                    it5.next().f31393a.b();
                }
            }
            if (arrayList != null) {
                Iterator it6 = arrayList.iterator();
                while (it6.hasNext()) {
                    ((iw.a) it6.next()).b(this);
                }
            }
            this.f31375i = false;
        }
    }

    public static class e implements Cloneable {

        /* renamed from: a, reason: collision with root package name */
        public iw f31393a;

        /* renamed from: b, reason: collision with root package name */
        public ArrayList<c> f31394b = null;

        /* renamed from: c, reason: collision with root package name */
        public ArrayList<c> f31395c = null;

        /* renamed from: d, reason: collision with root package name */
        public ArrayList<e> f31396d = null;

        /* renamed from: e, reason: collision with root package name */
        public ArrayList<e> f31397e = null;

        /* renamed from: f, reason: collision with root package name */
        public boolean f31398f = false;

        public e(iw iwVar) {
            this.f31393a = iwVar;
        }

        public final void a(c cVar) {
            if (this.f31394b == null) {
                this.f31394b = new ArrayList<>();
                this.f31396d = new ArrayList<>();
            }
            this.f31394b.add(cVar);
            if (!this.f31396d.contains(cVar.f31388c)) {
                this.f31396d.add(cVar.f31388c);
            }
            e eVar = cVar.f31388c;
            if (eVar.f31397e == null) {
                eVar.f31397e = new ArrayList<>();
            }
            eVar.f31397e.add(this);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e clone() {
            try {
                e eVar = (e) super.clone();
                eVar.f31393a = this.f31393a.clone();
                return eVar;
            } catch (CloneNotSupportedException unused) {
                throw new AssertionError();
            }
        }
    }

    private void a(List<iw> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f31373g = true;
        int i16 = 0;
        if (list.size() == 1) {
            a(list.get(0));
            return;
        }
        while (i16 < list.size() - 1) {
            b bVarA = a(list.get(i16));
            i16++;
            bVarA.b(list.get(i16));
        }
    }

    @Override // com.tencent.mapsdk.internal.iw
    public final void a(Interpolator interpolator) {
        Iterator<e> it = this.f31371e.iterator();
        while (it.hasNext()) {
            it.next().f31393a.a(interpolator);
        }
    }

    private b a(iw iwVar) {
        if (iwVar == null) {
            return null;
        }
        this.f31373g = true;
        return new b(iwVar);
    }

    private iy c(long j16) {
        if (j16 >= 0) {
            Iterator<e> it = this.f31371e.iterator();
            while (it.hasNext()) {
                it.next().f31393a.b(j16);
            }
            this.f31378l = j16;
            return this;
        }
        throw new IllegalArgumentException("duration must be a value of zero or greater");
    }

    @Override // com.tencent.mapsdk.internal.iw
    public final void a(long j16) {
        this.f31376j = j16;
    }

    @Override // com.tencent.mapsdk.internal.iw
    public final /* synthetic */ iw b(long j16) {
        if (j16 >= 0) {
            Iterator<e> it = this.f31371e.iterator();
            while (it.hasNext()) {
                it.next().f31393a.b(j16);
            }
            this.f31378l = j16;
            return this;
        }
        throw new IllegalArgumentException("duration must be a value of zero or greater");
    }

    @Override // com.tencent.mapsdk.internal.iw
    public final void a() {
        this.f31368b = false;
        this.f31375i = true;
        k();
        int size = this.f31372f.size();
        for (int i16 = 0; i16 < size; i16++) {
            e eVar = this.f31372f.get(i16);
            ArrayList<iw.a> arrayList = eVar.f31393a.f31367a;
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it = new ArrayList(arrayList).iterator();
                while (it.hasNext()) {
                    iw.a aVar = (iw.a) it.next();
                    if ((aVar instanceof d) || (aVar instanceof a)) {
                        eVar.f31393a.b(aVar);
                    }
                }
            }
        }
        final ArrayList arrayList2 = new ArrayList();
        for (int i17 = 0; i17 < size; i17++) {
            e eVar2 = this.f31372f.get(i17);
            if (this.f31374h == null) {
                this.f31374h = new a(this);
            }
            ArrayList<c> arrayList3 = eVar2.f31394b;
            if (arrayList3 != null && arrayList3.size() != 0) {
                int size2 = eVar2.f31394b.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    c cVar = eVar2.f31394b.get(i18);
                    cVar.f31388c.f31393a.a(new d(this, eVar2, cVar.f31389d));
                }
                eVar2.f31395c = (ArrayList) eVar2.f31394b.clone();
            } else {
                arrayList2.add(eVar2);
            }
            eVar2.f31393a.a(this.f31374h);
        }
        if (this.f31376j <= 0) {
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                e eVar3 = (e) it5.next();
                eVar3.f31393a.a();
                this.f31369c.add(eVar3.f31393a);
            }
        } else {
            jl jlVarB = jl.b(0.0d, 1.0d);
            this.f31377k = jlVarB;
            jlVarB.b(this.f31376j);
            this.f31377k.a(new ix() { // from class: com.tencent.mapsdk.internal.iy.1

                /* renamed from: a, reason: collision with root package name */
                boolean f31379a = false;

                @Override // com.tencent.mapsdk.internal.ix, com.tencent.mapsdk.internal.iw.a
                public final void a() {
                    this.f31379a = true;
                }

                @Override // com.tencent.mapsdk.internal.ix, com.tencent.mapsdk.internal.iw.a
                public final void b(iw iwVar) {
                    if (this.f31379a) {
                        return;
                    }
                    int size3 = arrayList2.size();
                    for (int i19 = 0; i19 < size3; i19++) {
                        e eVar4 = (e) arrayList2.get(i19);
                        eVar4.f31393a.a();
                        iy.this.f31369c.add(eVar4.f31393a);
                    }
                }
            });
            this.f31377k.a();
        }
        ArrayList<iw.a> arrayList4 = this.f31367a;
        if (arrayList4 != null) {
            ArrayList arrayList5 = (ArrayList) arrayList4.clone();
            int size3 = arrayList5.size();
            for (int i19 = 0; i19 < size3; i19++) {
                ((iw.a) arrayList5.get(i19)).a(this);
            }
        }
        if (this.f31371e.size() == 0 && this.f31376j == 0) {
            this.f31375i = false;
            ArrayList<iw.a> arrayList6 = this.f31367a;
            if (arrayList6 != null) {
                ArrayList arrayList7 = (ArrayList) arrayList6.clone();
                int size4 = arrayList7.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    ((iw.a) arrayList7.get(i26)).b(this);
                }
            }
        }
    }
}
