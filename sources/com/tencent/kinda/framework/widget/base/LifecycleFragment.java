package com.tencent.kinda.framework.widget.base;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragment;
import java.util.List;

/* loaded from: classes12.dex */
abstract class LifecycleFragment extends MMFragment implements FragmentLifecycle {
    private static final String TAG = "MicroMsg.LifecycleFragment";
    protected State mState = State.INITIAL;

    public enum State {
        INITIAL(0),
        CREATED(1),
        STARTED(2),
        RESUMED(3),
        PAUSED(4),
        STOPPED(5),
        DESTROYED(6);

        private int value;

        State(int i16) {
            this.value = i16;
        }
    }

    private void _callFragmentOnCreate() {
        if (this.mState == State.INITIAL) {
            this.mState = State.CREATED;
            onFragmentOnCreate();
        }
    }

    private void _callFragmentOnDestroy() {
        if (this.mState == State.STOPPED) {
            this.mState = State.DESTROYED;
            onFragmentOnDestroy();
        }
    }

    private void _callFragmentOnPause() {
        State state = this.mState;
        if (state == State.RESUMED || state == State.STARTED) {
            this.mState = State.PAUSED;
            onFragmentOnPause();
        }
    }

    private void _callFragmentOnResume() {
        State state = this.mState;
        if (state == State.STARTED || state == State.PAUSED) {
            this.mState = State.RESUMED;
            onFragmentOnResume();
        }
    }

    private void _callFragmentOnStart() {
        State state = this.mState;
        if (state == State.CREATED || state == State.STOPPED) {
            this.mState = State.STARTED;
            onFragmentOnStart();
        }
    }

    private void _callFragmentOnStop() {
        if (this.mState == State.PAUSED) {
            this.mState = State.STOPPED;
            onFragmentOnStop();
        }
    }

    private void _fixCallOnResumeOrOnPause() {
        if (getActivity() == null) {
            m2.s(TAG, "null activity when call", null);
            return;
        }
        List<Fragment> fragments = getActivity().getSupportFragmentManager().getFragments();
        if (fragments.size() < 1 || fragments.get(fragments.size() - 1) != this) {
            _callFragmentOnPause();
        } else {
            _callFragmentOnResume();
        }
    }

    private void _fixOnPauseNotCallingProblem() {
        if (getActivity() == null) {
            m2.s(TAG, "null activity when call", null);
            return;
        }
        List<Fragment> fragments = getActivity().getSupportFragmentManager().getFragments();
        if (fragments.size() >= 2) {
            Fragment fragment = fragments.get(fragments.size() - 2);
            if (fragment instanceof LifecycleFragment) {
                ((LifecycleFragment) fragment)._callFragmentOnPause();
            }
        }
    }

    private void _fixOnResumeNotCallingProblem() {
        if (getActivity() == null) {
            m2.s(TAG, "null activity when call", null);
            return;
        }
        List<Fragment> fragments = getActivity().getSupportFragmentManager().getFragments();
        if (fragments.size() >= 1) {
            Fragment fragment = fragments.get(fragments.size() - 1);
            if (fragment instanceof LifecycleFragment) {
                ((LifecycleFragment) fragment)._callFragmentOnResume();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        _callFragmentOnCreate();
        _fixOnPauseNotCallingProblem();
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        _callFragmentOnDestroy();
        _fixOnResumeNotCallingProblem();
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _callFragmentOnDestroy();
        _fixOnResumeNotCallingProblem();
    }

    public void onFragmentOnCreate() {
        toString();
    }

    public void onFragmentOnDestroy() {
        toString();
    }

    public void onFragmentOnPause() {
        toString();
    }

    public void onFragmentOnResume() {
        toString();
    }

    public void onFragmentOnStart() {
        toString();
    }

    public void onFragmentOnStop() {
        toString();
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        _callFragmentOnPause();
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        _fixCallOnResumeOrOnPause();
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        _callFragmentOnStart();
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        _callFragmentOnStop();
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        _callFragmentOnCreate();
        _fixOnPauseNotCallingProblem();
    }
}
