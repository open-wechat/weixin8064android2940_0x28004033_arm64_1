package androidx.fragment.app;

import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class a extends i2 implements k1, q1 {

    /* renamed from: q */
    public final FragmentManager f6925q;

    /* renamed from: r */
    public boolean f6926r;

    /* renamed from: s */
    public int f6927s;

    public a(FragmentManager fragmentManager) {
        super(fragmentManager.getFragmentFactory(), fragmentManager.getHost() != null ? fragmentManager.getHost().f7169e.getClassLoader() : null);
        this.f6927s = -1;
        this.f6925q = fragmentManager;
    }

    public static boolean v(h2 h2Var) {
        Fragment fragment = h2Var.f7005b;
        return (fragment == null || !fragment.mAdded || fragment.mView == null || fragment.mDetached || fragment.mHidden || !fragment.isPostponed()) ? false : true;
    }

    @Override // androidx.fragment.app.q1
    public boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (FragmentManager.isLoggingEnabled(2)) {
            toString();
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f7026g) {
            return true;
        }
        this.f6925q.addBackStackState(this);
        return true;
    }

    @Override // androidx.fragment.app.i2
    public int d() {
        return p(false);
    }

    @Override // androidx.fragment.app.i2
    public int e() {
        return p(true);
    }

    @Override // androidx.fragment.app.i2
    public void f() {
        if (this.f7026g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f7027h = false;
        this.f6925q.execSingleAction(this, false);
    }

    @Override // androidx.fragment.app.i2
    public void g() {
        if (this.f7026g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f7027h = false;
        this.f6925q.execSingleAction(this, true);
    }

    @Override // androidx.fragment.app.i2
    public void h(int i16, Fragment fragment, String str, int i17) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str2 = fragment.mTag;
            if (str2 != null && !str.equals(str2)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
            fragment.mTag = str;
        }
        if (i16 != 0) {
            if (i16 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i18 = fragment.mFragmentId;
            if (i18 != 0 && i18 != i16) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i16);
            }
            fragment.mFragmentId = i16;
            fragment.mContainerId = i16;
        }
        b(new h2(i17, fragment));
        fragment.mFragmentManager = this.f6925q;
    }

    @Override // androidx.fragment.app.i2
    public i2 i(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f6925q) {
            b(new h2(4, fragment));
            return this;
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.i2
    public i2 j(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f6925q) {
            b(new h2(3, fragment));
            return this;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.i2
    public i2 m(Fragment fragment, androidx.lifecycle.n nVar) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        FragmentManager fragmentManager2 = this.f6925q;
        if (fragmentManager != fragmentManager2) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + fragmentManager2);
        }
        if (nVar == androidx.lifecycle.n.INITIALIZED && fragment.mState > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + nVar + " after the Fragment has been created");
        }
        if (nVar != androidx.lifecycle.n.DESTROYED) {
            b(new h2(10, fragment, nVar));
            return this;
        }
        throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + nVar + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
    }

    @Override // androidx.fragment.app.i2
    public i2 n(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f6925q) {
            b(new h2(5, fragment));
            return this;
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public void o(int i16) {
        if (this.f7026g) {
            if (FragmentManager.isLoggingEnabled(2)) {
                toString();
            }
            ArrayList arrayList = this.f7020a;
            int size = arrayList.size();
            for (int i17 = 0; i17 < size; i17++) {
                h2 h2Var = (h2) arrayList.get(i17);
                Fragment fragment = h2Var.f7005b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i16;
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Objects.toString(h2Var.f7005b);
                        int i18 = h2Var.f7005b.mBackStackNesting;
                    }
                }
            }
        }
    }

    public int p(boolean z16) {
        if (this.f6926r) {
            throw new IllegalStateException("commit already called");
        }
        if (FragmentManager.isLoggingEnabled(2)) {
            toString();
            PrintWriter printWriter = new PrintWriter(new f3("FragmentManager"));
            q("  ", printWriter, true);
            printWriter.close();
        }
        this.f6926r = true;
        boolean z17 = this.f7026g;
        FragmentManager fragmentManager = this.f6925q;
        if (z17) {
            this.f6927s = fragmentManager.allocBackStackIndex();
        } else {
            this.f6927s = -1;
        }
        fragmentManager.enqueueAction(this, z16);
        return this.f6927s;
    }

    public void q(String str, PrintWriter printWriter, boolean z16) {
        String str2;
        if (z16) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f7028i);
            printWriter.print(" mIndex=");
            printWriter.print(this.f6927s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f6926r);
            if (this.f7025f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f7025f));
            }
            if (this.f7021b != 0 || this.f7022c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f7021b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f7022c));
            }
            if (this.f7023d != 0 || this.f7024e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f7023d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f7024e));
            }
            if (this.f7029j != 0 || this.f7030k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f7029j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f7030k);
            }
            if (this.f7031l != 0 || this.f7032m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f7031l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f7032m);
            }
        }
        ArrayList arrayList = this.f7020a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            h2 h2Var = (h2) arrayList.get(i16);
            switch (h2Var.f7004a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + h2Var.f7004a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i16);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(h2Var.f7005b);
            if (z16) {
                if (h2Var.f7006c != 0 || h2Var.f7007d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(h2Var.f7006c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(h2Var.f7007d));
                }
                if (h2Var.f7008e != 0 || h2Var.f7009f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(h2Var.f7008e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(h2Var.f7009f));
                }
            }
        }
    }

    public void r() {
        ArrayList arrayList = this.f7020a;
        int size = arrayList.size();
        int i16 = 0;
        while (true) {
            FragmentManager fragmentManager = this.f6925q;
            if (i16 >= size) {
                if (this.f7035p || FragmentManager.USE_STATE_MANAGER) {
                    return;
                }
                fragmentManager.moveToState(fragmentManager.mCurState, true);
                return;
            }
            h2 h2Var = (h2) arrayList.get(i16);
            Fragment fragment = h2Var.f7005b;
            if (fragment != null) {
                fragment.setPopDirection(false);
                fragment.setAnimations(h2Var.f7006c, h2Var.f7007d, h2Var.f7008e, h2Var.f7009f);
                fragment.setNextTransition(this.f7025f);
                fragment.setSharedElementNames(this.f7033n, this.f7034o);
            }
            switch (h2Var.f7004a) {
                case 1:
                    fragmentManager.setExitAnimationOrder(fragment, false);
                    fragmentManager.addFragment(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + h2Var.f7004a);
                case 3:
                    fragmentManager.removeFragment(fragment);
                    break;
                case 4:
                    fragmentManager.hideFragment(fragment);
                    break;
                case 5:
                    fragmentManager.setExitAnimationOrder(fragment, false);
                    fragmentManager.showFragment(fragment);
                    break;
                case 6:
                    fragmentManager.detachFragment(fragment);
                    break;
                case 7:
                    fragmentManager.setExitAnimationOrder(fragment, false);
                    fragmentManager.attachFragment(fragment);
                    break;
                case 8:
                    fragmentManager.setPrimaryNavigationFragment(fragment);
                    break;
                case 9:
                    fragmentManager.setPrimaryNavigationFragment(null);
                    break;
                case 10:
                    fragmentManager.setMaxLifecycle(fragment, h2Var.f7011h);
                    break;
            }
            if (!this.f7035p && h2Var.f7004a != 1 && fragment != null && !FragmentManager.USE_STATE_MANAGER) {
                fragmentManager.moveFragmentToExpectedState(fragment);
            }
            i16++;
        }
    }

    public void s(boolean z16) {
        ArrayList arrayList = this.f7020a;
        int size = arrayList.size() - 1;
        while (true) {
            FragmentManager fragmentManager = this.f6925q;
            if (size < 0) {
                if (this.f7035p || !z16 || FragmentManager.USE_STATE_MANAGER) {
                    return;
                }
                fragmentManager.moveToState(fragmentManager.mCurState, true);
                return;
            }
            h2 h2Var = (h2) arrayList.get(size);
            Fragment fragment = h2Var.f7005b;
            if (fragment != null) {
                fragment.setPopDirection(true);
                fragment.setAnimations(h2Var.f7006c, h2Var.f7007d, h2Var.f7008e, h2Var.f7009f);
                fragment.setNextTransition(FragmentManager.reverseTransit(this.f7025f));
                fragment.setSharedElementNames(this.f7034o, this.f7033n);
            }
            switch (h2Var.f7004a) {
                case 1:
                    fragmentManager.setExitAnimationOrder(fragment, true);
                    fragmentManager.removeFragment(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + h2Var.f7004a);
                case 3:
                    fragmentManager.addFragment(fragment);
                    break;
                case 4:
                    fragmentManager.showFragment(fragment);
                    break;
                case 5:
                    fragmentManager.setExitAnimationOrder(fragment, true);
                    fragmentManager.hideFragment(fragment);
                    break;
                case 6:
                    fragmentManager.attachFragment(fragment);
                    break;
                case 7:
                    fragmentManager.setExitAnimationOrder(fragment, true);
                    fragmentManager.detachFragment(fragment);
                    break;
                case 8:
                    fragmentManager.setPrimaryNavigationFragment(null);
                    break;
                case 9:
                    fragmentManager.setPrimaryNavigationFragment(fragment);
                    break;
                case 10:
                    fragmentManager.setMaxLifecycle(fragment, h2Var.f7010g);
                    break;
            }
            if (!this.f7035p && h2Var.f7004a != 3 && fragment != null && !FragmentManager.USE_STATE_MANAGER) {
                fragmentManager.moveFragmentToExpectedState(fragment);
            }
            size--;
        }
    }

    public boolean t(int i16) {
        ArrayList arrayList = this.f7020a;
        int size = arrayList.size();
        for (int i17 = 0; i17 < size; i17++) {
            Fragment fragment = ((h2) arrayList.get(i17)).f7005b;
            int i18 = fragment != null ? fragment.mContainerId : 0;
            if (i18 != 0 && i18 == i16) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder(128);
        sb6.append("BackStackEntry{");
        sb6.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f6927s >= 0) {
            sb6.append(" #");
            sb6.append(this.f6927s);
        }
        if (this.f7028i != null) {
            sb6.append(" ");
            sb6.append(this.f7028i);
        }
        sb6.append("}");
        return sb6.toString();
    }

    public boolean u(ArrayList arrayList, int i16, int i17) {
        if (i17 == i16) {
            return false;
        }
        ArrayList arrayList2 = this.f7020a;
        int size = arrayList2.size();
        int i18 = -1;
        for (int i19 = 0; i19 < size; i19++) {
            Fragment fragment = ((h2) arrayList2.get(i19)).f7005b;
            int i26 = fragment != null ? fragment.mContainerId : 0;
            if (i26 != 0 && i26 != i18) {
                for (int i27 = i16; i27 < i17; i27++) {
                    a aVar = (a) arrayList.get(i27);
                    int size2 = aVar.f7020a.size();
                    for (int i28 = 0; i28 < size2; i28++) {
                        Fragment fragment2 = ((h2) aVar.f7020a.get(i28)).f7005b;
                        if ((fragment2 != null ? fragment2.mContainerId : 0) == i26) {
                            return true;
                        }
                    }
                }
                i18 = i26;
            }
        }
        return false;
    }
}
