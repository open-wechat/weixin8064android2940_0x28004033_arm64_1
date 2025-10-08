package ul;

import android.graphics.Canvas;
import android.graphics.Matrix;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Stack;

/* loaded from: classes13.dex */
public class d implements m {

    /* renamed from: d, reason: collision with root package name */
    public Stack f373947d;

    /* renamed from: e, reason: collision with root package name */
    public Stack f373948e;

    /* renamed from: f, reason: collision with root package name */
    public final Matrix f373949f = new Matrix();

    @Override // ul.m
    public void F(boolean z16) {
        m2.j("MicroMsg.CropCache", "[onSave] size:%s", Integer.valueOf(this.f373947d.size()));
        Stack stack = this.f373948e;
        if (stack != null) {
            stack.clear();
        }
        this.f373948e = (Stack) this.f373947d.clone();
        if (z16) {
            this.f373947d.clear();
        }
    }

    @Override // ul.m
    public void I(boolean z16) {
        m2.j("MicroMsg.CropCache", "[onRestore] size:%s", Integer.valueOf(this.f373947d.size()));
        this.f373947d.clear();
        Stack stack = this.f373948e;
        if (stack != null) {
            m2.j("MicroMsg.CropCache", "[onRestore] %s", Integer.valueOf(stack.size()));
            this.f373947d.addAll(this.f373948e);
            if (z16) {
                this.f373948e.clear();
            }
        }
    }

    @Override // ul.m
    public int T(boolean z16) {
        if (z16) {
            Stack stack = this.f373947d;
            if (stack != null) {
                return stack.size();
            }
            return 0;
        }
        Stack stack2 = this.f373948e;
        if (stack2 != null) {
            return stack2.size();
        }
        return 0;
    }

    @Override // ul.m
    public void V(Canvas canvas) {
    }

    @Override // ul.m
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void add(gf0.c cVar) {
        Stack stack = this.f373947d;
        if (stack != null) {
            stack.push(cVar);
        }
    }

    @Override // ul.m
    public void clear() {
        Stack stack = this.f373947d;
        if (stack != null) {
            stack.clear();
        }
    }

    @Override // ul.m
    public void n(Canvas canvas, boolean z16) {
    }

    @Override // ul.m
    public void onCreate() {
        m2.j("MicroMsg.CropCache", "[onCreate]", null);
        this.f373947d = new Stack();
    }

    @Override // ul.m
    public void onDestroy() {
        Stack stack = this.f373947d;
        if (stack != null) {
            stack.clear();
        }
        Stack stack2 = this.f373948e;
        if (stack2 != null) {
            stack2.clear();
        }
        this.f373949f.reset();
    }

    @Override // ul.m
    public Object pop() {
        if (this.f373947d.size() > 0) {
            return (gf0.c) this.f373947d.pop();
        }
        m2.e("MicroMsg.CropCache", "[pop]", null);
        return null;
    }

    @Override // ul.m
    public void z0() {
    }
}
