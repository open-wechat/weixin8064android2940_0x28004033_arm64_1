package nb1;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public abstract class b implements k {

    /* renamed from: b */
    public final g f309606b;

    /* renamed from: c */
    public final i f309607c;

    /* renamed from: d */
    public View f309608d;

    /* renamed from: e */
    public WebChromeClient.CustomViewCallback f309609e;

    /* renamed from: f */
    public int f309610f;

    /* renamed from: g */
    public ViewGroup.LayoutParams f309611g;

    /* renamed from: h */
    public ViewGroup f309612h;

    /* renamed from: j */
    public View f309614j;

    /* renamed from: a */
    public final i f309605a = new a(this);

    /* renamed from: i */
    public final Set f309613i = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: k */
    public boolean f309615k = false;

    public b(g gVar, i iVar) {
        this.f309607c = iVar;
        this.f309606b = gVar;
    }

    @Override // nb1.k
    public void b(WebChromeClient.CustomViewCallback customViewCallback) {
        this.f309609e = customViewCallback;
    }

    @Override // nb1.k
    public final boolean c() {
        return this.f309615k;
    }

    @Override // nb1.k
    public void d(c cVar) {
        if (cVar == null) {
            return;
        }
        this.f309613i.add(cVar);
    }

    @Override // nb1.k
    public void e(View view, int i16) {
        this.f309615k = true;
        i iVar = this.f309607c;
        if (iVar == null) {
            iVar = this.f309605a;
        }
        View view2 = this.f309608d;
        this.f309614j = view2;
        this.f309608d = view;
        if (view2 == null) {
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                this.f309612h = viewGroup;
                this.f309610f = viewGroup.indexOfChild(view);
                this.f309611g = view.getLayoutParams();
                this.f309612h.removeView(view);
            } else {
                this.f309610f = 0;
                this.f309612h = null;
                this.f309611g = null;
            }
            ViewGroup viewGroupA = iVar.a(view);
            viewGroupA.addView(view, new ViewGroup.LayoutParams(-1, -1));
            viewGroupA.bringChildToFront(view);
            ViewParent parent = viewGroupA.getParent();
            if (parent != null) {
                parent.bringChildToFront(viewGroupA);
            }
            view.setX(0.0f);
            view.setY(0.0f);
        }
    }

    @Override // nb1.k
    public void f(c cVar) {
        if (cVar == null) {
            return;
        }
        this.f309613i.remove(cVar);
    }

    @Override // nb1.k
    public boolean g() {
        if (this.f309608d == null) {
            return false;
        }
        WebChromeClient.CustomViewCallback customViewCallback = this.f309609e;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
        }
        if (this.f309608d.getParent() instanceof ViewGroup) {
            ((ViewGroup) this.f309608d.getParent()).removeView(this.f309608d);
        }
        ViewGroup viewGroup = this.f309612h;
        if (viewGroup != null) {
            viewGroup.addView(this.f309608d, this.f309610f, this.f309611g);
        }
        this.f309608d = null;
        this.f309609e = null;
        this.f309615k = false;
        return true;
    }

    public void i() {
        Iterator it = this.f309613i.iterator();
        while (it.hasNext()) {
            ((c) it.next()).p();
        }
    }

    @Override // nb1.k
    public void release() {
        g();
        this.f309613i.clear();
        this.f309609e = null;
    }
}
