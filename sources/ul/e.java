package ul;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Stack;

/* loaded from: classes12.dex */
public class e implements m {

    /* renamed from: d, reason: collision with root package name */
    public Stack f373950d;

    /* renamed from: e, reason: collision with root package name */
    public Stack f373951e;

    /* renamed from: f, reason: collision with root package name */
    public int f373952f;

    @Override // ul.m
    public void F(boolean z16) {
        m2.j("MicroMsg.DoodleCache", "[onSave] size:%s", Integer.valueOf(this.f373950d.size()));
        Stack stack = this.f373951e;
        if (stack != null) {
            stack.clear();
        }
        this.f373951e = (Stack) this.f373950d.clone();
        if (z16) {
            this.f373950d.clear();
        }
    }

    @Override // ul.m
    public void I(boolean z16) {
        m2.j("MicroMsg.DoodleCache", "[onRestore] size:%s", Integer.valueOf(this.f373950d.size()));
        this.f373950d.clear();
        Stack stack = this.f373951e;
        if (stack != null) {
            m2.j("MicroMsg.DoodleCache", "[onRestore] %s", Integer.valueOf(stack.size()));
            this.f373950d.addAll(this.f373951e);
            if (z16) {
                this.f373951e.clear();
            }
        }
    }

    @Override // ul.m
    public int T(boolean z16) {
        if (z16) {
            Stack stack = this.f373950d;
            if (stack != null) {
                return stack.size();
            }
            return 0;
        }
        Stack stack2 = this.f373951e;
        if (stack2 != null) {
            return stack2.size();
        }
        return 0;
    }

    @Override // ul.m
    public void V(Canvas canvas) {
        Iterator it = this.f373950d.iterator();
        while (it.hasNext()) {
            ((gf0.d) it.next()).a(canvas);
        }
    }

    public void a(gf0.d dVar) {
        Iterator it = this.f373950d.iterator();
        while (it.hasNext()) {
            if (((gf0.d) it.next()).f237910n == dVar.f237910n) {
                it.remove();
            }
        }
    }

    @Override // ul.m
    public void add(Object obj) {
        gf0.d dVar = (gf0.d) obj;
        Stack stack = this.f373950d;
        if (stack != null) {
            stack.push(dVar);
        }
    }

    @Override // ul.m
    public void clear() {
        Stack stack = this.f373950d;
        if (stack != null) {
            stack.clear();
        }
    }

    @Override // ul.m
    public void n(Canvas canvas, boolean z16) {
        if (z16) {
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            Iterator it = this.f373950d.iterator();
            while (it.hasNext()) {
                ((gf0.d) it.next()).a(canvas);
            }
            return;
        }
        Stack stack = this.f373950d;
        gf0.d dVar = (stack == null || stack.size() <= 0) ? null : (gf0.d) this.f373950d.peek();
        if (dVar != null) {
            dVar.a(canvas);
        }
    }

    @Override // ul.m
    public void onCreate() {
        this.f373950d = new Stack();
    }

    @Override // ul.m
    public void onDestroy() {
        m2.j("MicroMsg.DoodleCache", "[onDestroy]", null);
        Stack stack = this.f373950d;
        if (stack != null) {
            stack.clear();
        }
        Stack stack2 = this.f373951e;
        if (stack2 != null) {
            stack2.clear();
        }
    }

    @Override // ul.m
    public Object pop() {
        if (this.f373950d.size() <= 0) {
            return null;
        }
        return (gf0.d) this.f373950d.pop();
    }

    @Override // ul.m
    public void z0() {
        this.f373952f++;
    }
}
