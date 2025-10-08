package ul;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Stack;

/* loaded from: classes13.dex */
public class g implements m {

    /* renamed from: d, reason: collision with root package name */
    public Stack f373956d;

    /* renamed from: e, reason: collision with root package name */
    public Stack f373957e;

    @Override // ul.m
    public void F(boolean z16) {
        m2.j("MicroMsg.EmojiAndTextCache", "[%s] [onSave] size:%s isExit:%s", Integer.valueOf(hashCode()), Integer.valueOf(this.f373956d.size()), Boolean.valueOf(z16));
        Stack stack = this.f373957e;
        if (stack != null) {
            stack.clear();
        }
        this.f373957e = new Stack();
        Iterator it = this.f373956d.iterator();
        while (it.hasNext()) {
            this.f373957e.push(((gf0.f) it.next()).clone());
        }
        m2.j("MicroMsg.EmojiAndTextCache", "[%s] [onSave] mCurStack size:%s, mLastStack size:%s", Integer.valueOf(hashCode()), Integer.valueOf(this.f373956d.size()), Integer.valueOf(this.f373957e.size()));
        if (z16) {
            this.f373956d.clear();
            Iterator it5 = this.f373957e.iterator();
            while (it5.hasNext()) {
                ((gf0.f) it5.next()).v();
            }
        }
    }

    @Override // ul.m
    public void I(boolean z16) {
        m2.j("MicroMsg.EmojiAndTextCache", "[%s] [onRestore] size:%s isExit:%s", Integer.valueOf(hashCode()), Integer.valueOf(this.f373956d.size()), Boolean.valueOf(z16));
        this.f373956d.clear();
        Stack stack = this.f373957e;
        if (stack != null) {
            m2.j("MicroMsg.EmojiAndTextCache", "[onRestore] %s", Integer.valueOf(stack.size()));
            this.f373956d.addAll(this.f373957e);
        }
        m2.j("MicroMsg.EmojiAndTextCache", "[%s] [onRestore] mCurStack size:%s ", Integer.valueOf(hashCode()), Integer.valueOf(this.f373956d.size()));
        if (z16) {
            Iterator it = this.f373956d.iterator();
            while (it.hasNext()) {
                ((gf0.f) it.next()).v();
            }
            Stack stack2 = this.f373957e;
            if (stack2 != null) {
                stack2.clear();
                return;
            }
            return;
        }
        Iterator it5 = this.f373956d.iterator();
        while (it5.hasNext()) {
            gf0.f fVar = (gf0.f) it5.next();
            Bitmap bitmap = fVar.f237917g;
            if (bitmap == null || bitmap.isRecycled()) {
                fVar.f237917g = fVar.j(fVar.r());
            }
        }
    }

    @Override // ul.m
    public int T(boolean z16) {
        if (z16) {
            Stack stack = this.f373956d;
            if (stack != null) {
                return stack.size();
            }
            return 0;
        }
        Stack stack2 = this.f373957e;
        if (stack2 != null) {
            return stack2.size();
        }
        return 0;
    }

    @Override // ul.m
    public void V(Canvas canvas) {
        Iterator it = this.f373956d.iterator();
        m2.j("MicroMsg.EmojiAndTextCache", "onFinalGenerate: count=%d", Integer.valueOf(this.f373956d.size()));
        while (it.hasNext()) {
            gf0.f fVar = (gf0.f) it.next();
            fVar.y(false);
            fVar.i(canvas);
        }
    }

    @Override // ul.m
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void add(gf0.f fVar) {
        Stack stack = this.f373956d;
        if (stack != null) {
            stack.push(fVar);
            m2.j("MicroMsg.EmojiAndTextCache", "add item %s", fVar);
        }
    }

    public gf0.f b(String str) {
        m2.j("MicroMsg.EmojiAndTextCache", "[delete] id:%s", str);
        Stack stack = this.f373956d;
        if (stack != null && stack.size() > 0) {
            gf0.f fVar = (gf0.f) this.f373956d.peek();
            if (fVar.s().equalsIgnoreCase(str)) {
                this.f373956d.pop();
                return fVar;
            }
            m2.e("MicroMsg.EmojiAndTextCache", "[delete] id:%s emojiItem:%s", str, fVar);
        }
        return null;
    }

    public int[] c(boolean z16) {
        int[] iArr = new int[2];
        if (z16) {
            Iterator it = this.f373956d.iterator();
            while (it.hasNext()) {
                if (((gf0.f) it.next()) instanceof gf0.p) {
                    iArr[1] = iArr[1] + 1;
                } else {
                    iArr[0] = iArr[0] + 1;
                }
            }
        } else {
            Stack stack = this.f373957e;
            if (stack != null) {
                Iterator it5 = stack.iterator();
                while (it5.hasNext()) {
                    if (((gf0.f) it5.next()) instanceof gf0.p) {
                        iArr[1] = iArr[1] + 1;
                    } else {
                        iArr[0] = iArr[0] + 1;
                    }
                }
            }
        }
        return iArr;
    }

    @Override // ul.m
    public void clear() {
        if (this.f373956d != null) {
            m2.j("MicroMsg.EmojiAndTextCache", "clear: ", null);
            this.f373956d.clear();
        }
    }

    public String[] d(boolean z16, String str) {
        String[] strArr = {"", ""};
        if (z16) {
            Iterator it = this.f373956d.iterator();
            while (it.hasNext()) {
                gf0.f fVar = (gf0.f) it.next();
                if (fVar instanceof gf0.p) {
                    strArr[1] = strArr[1] + ((gf0.p) fVar).E.toString() + str;
                } else {
                    strArr[0] = strArr[0] + fVar.f237916f.getMd5() + str;
                }
            }
        } else {
            Stack stack = this.f373957e;
            if (stack != null) {
                Iterator it5 = stack.iterator();
                while (it5.hasNext()) {
                    gf0.f fVar2 = (gf0.f) it5.next();
                    if (fVar2 instanceof gf0.p) {
                        strArr[1] = strArr[1] + ((gf0.p) fVar2).E.toString() + str;
                    } else {
                        strArr[0] = strArr[0] + fVar2.f237916f.getMd5() + str;
                    }
                }
            }
        }
        return strArr;
    }

    public Stack e(boolean z16) {
        return z16 ? this.f373956d : this.f373957e;
    }

    public ListIterator f() {
        Stack stack = this.f373956d;
        return stack.listIterator(stack.size());
    }

    public gf0.f g() {
        Stack stack = this.f373956d;
        if (stack == null || stack.size() <= 0) {
            return null;
        }
        return (gf0.f) this.f373956d.peek();
    }

    public void h(String str) {
        Iterator it = this.f373956d.iterator();
        while (it.hasNext()) {
            if (((gf0.f) it.next()).f237931x.equals(str)) {
                it.remove();
            }
        }
    }

    public void i(gf0.f fVar) {
        if (fVar == null) {
            return;
        }
        int iIndexOf = this.f373956d.indexOf(fVar);
        this.f373956d.remove(iIndexOf);
        this.f373956d.push(fVar);
        m2.j("MicroMsg.EmojiAndTextCache", "updateSelectedItem index:%s, item:%s", Integer.valueOf(iIndexOf), fVar);
    }

    @Override // ul.m
    public void n(Canvas canvas, boolean z16) {
        if (!z16) {
            gf0.f fVarG = g();
            if (fVarG == null || fVarG.u()) {
                return;
            }
            fVarG.i(canvas);
            return;
        }
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        Iterator it = this.f373956d.iterator();
        while (it.hasNext()) {
            gf0.f fVar = (gf0.f) it.next();
            if (!fVar.u()) {
                fVar.i(canvas);
            }
        }
    }

    @Override // ul.m
    public void onCreate() {
        m2.o("MicroMsg.EmojiAndTextCache", "[%s] [onCreate]", Integer.valueOf(hashCode()));
        this.f373956d = new Stack();
    }

    @Override // ul.m
    public void onDestroy() {
        m2.j("MicroMsg.EmojiAndTextCache", "[onDestroy]", null);
        Stack stack = this.f373956d;
        if (stack != null) {
            Iterator it = stack.iterator();
            while (it.hasNext()) {
                ((gf0.f) it.next()).clear();
            }
            this.f373956d.clear();
        }
        Stack stack2 = this.f373957e;
        if (stack2 != null) {
            Iterator it5 = stack2.iterator();
            while (it5.hasNext()) {
                ((gf0.f) it5.next()).clear();
            }
            this.f373957e.clear();
        }
    }

    @Override // ul.m
    public Object pop() {
        gf0.f fVar = (gf0.f) this.f373956d.pop();
        m2.j("MicroMsg.EmojiAndTextCache", "pop item %s", fVar);
        return fVar;
    }

    @Override // ul.m
    public void z0() {
    }
}
