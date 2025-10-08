package fw4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class c extends a implements b {

    /* renamed from: d, reason: collision with root package name */
    public final List f233937d = new ArrayList();

    @Override // fw4.b
    public void onPageEnterAnimBegin() {
        Iterator it = this.f233937d.iterator();
        while (it.hasNext()) {
            ((b) it.next()).onPageEnterAnimBegin();
        }
    }

    @Override // fw4.b
    public void onPageEnterAnimEnd() {
        Iterator it = this.f233937d.iterator();
        while (it.hasNext()) {
            ((b) it.next()).onPageEnterAnimEnd();
        }
    }

    @Override // fw4.b
    public void onPageExitAnimBegin() {
        Iterator it = this.f233937d.iterator();
        while (it.hasNext()) {
            ((b) it.next()).onPageExitAnimBegin();
        }
    }

    @Override // fw4.b
    public void onPageExitAnimEnd() {
        Iterator it = this.f233937d.iterator();
        while (it.hasNext()) {
            ((b) it.next()).onPageExitAnimEnd();
        }
    }

    @Override // fw4.b
    public void onPagePopEnterAnimBegin() {
        Iterator it = this.f233937d.iterator();
        while (it.hasNext()) {
            ((b) it.next()).onPagePopEnterAnimBegin();
        }
    }

    @Override // fw4.b
    public void onPagePopEnterAnimEnd() {
        Iterator it = this.f233937d.iterator();
        while (it.hasNext()) {
            ((b) it.next()).onPagePopEnterAnimEnd();
        }
    }

    @Override // fw4.b
    public void onPagePopExitAnimBegin() {
        Iterator it = this.f233937d.iterator();
        while (it.hasNext()) {
            ((b) it.next()).onPagePopExitAnimBegin();
        }
    }

    @Override // fw4.b
    public void onPagePopExitAnimEnd() {
        Iterator it = this.f233937d.iterator();
        while (it.hasNext()) {
            ((b) it.next()).onPagePopExitAnimEnd();
        }
    }
}
